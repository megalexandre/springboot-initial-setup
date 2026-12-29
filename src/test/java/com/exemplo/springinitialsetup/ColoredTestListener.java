package com.exemplo.springinitialsetup;

import java.util.Arrays;

import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.TestExecutionResult.Status;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

/**
 * Mostra o resultado de cada teste (JUnit e Cucumber) no console:
 * sucesso em verde, numa linha; falha em vermelho, com a mensagem e o local do erro.
 * É registrado em META-INF/services/org.junit.platform.launcher.TestExecutionListener.
 */
public class ColoredTestListener implements TestExecutionListener {

	private static final String RED = "31";
	private static final String GREEN = "32";
	private static final String YELLOW = "33";
	private static final String BOLD = "1";

	private static final String PROJECT_PACKAGE = "com.exemplo.";
	/** O Cucumber usa este símbolo no stack trace para apontar o step do arquivo .feature. */
	private static final String CUCUMBER_STEP = "✽";

	private TestPlan testPlan;
	private String currentGroup;

	@Override
	public void testPlanExecutionStarted(TestPlan testPlan) {
		this.testPlan = testPlan;
		this.currentGroup = null;
	}

	@Override
	public void executionFinished(TestIdentifier test, TestExecutionResult result) {
		// Classes e features só aparecem quando elas mesmas falham (ex.: erro num @BeforeAll)
		if (!test.isTest() && result.getStatus() != Status.FAILED) {
			return;
		}
		printGroup(test);
		switch (result.getStatus()) {
			case SUCCESSFUL -> print(GREEN, "  ✔ " + test.getDisplayName());
			case ABORTED -> print(YELLOW, "  - " + test.getDisplayName() + " (abortado)");
			case FAILED -> {
				print(RED, "  ✘ " + test.getDisplayName());
				result.getThrowable().ifPresent(this::printError);
			}
		}
	}

	@Override
	public void executionSkipped(TestIdentifier test, String reason) {
		printGroup(test);
		print(YELLOW, "  - " + test.getDisplayName() + " (ignorado: " + reason + ")");
	}

	private void printGroup(TestIdentifier test) {
		String group = testPlan.getParent(test).map(TestIdentifier::getDisplayName).orElse("");
		if (!group.equals(currentGroup)) {
			currentGroup = group;
			System.out.println();
			print(BOLD, group);
		}
	}

	private void printError(Throwable error) {
		printIndented(error.toString());
		Arrays.stream(error.getStackTrace())
			.filter(frame -> frame.getClassName().startsWith(PROJECT_PACKAGE)
					|| frame.getClassName().startsWith(CUCUMBER_STEP))
			.forEach(frame -> printIndented("  em " + frame));
		if (error.getCause() != null) {
			printIndented("Causado por:");
			printError(error.getCause());
		}
	}

	private void printIndented(String text) {
		text.lines().filter(line -> !line.isBlank()).forEach(line -> print(RED, "      " + line));
	}

	private void print(String color, String text) {
		System.out.println("\u001B[" + color + "m" + text + "\u001B[0m");
	}
}
