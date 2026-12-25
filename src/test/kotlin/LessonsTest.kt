import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

/** Runs the lessons through the same runner as `./gradlew run` and checks the console output. */
class LessonsTest {

    @Test
    fun `every non-interactive lesson runs`() {
        val output = run("run-all")
        listOf(
            "max = 12",
            "Invalid student rejected: Student id must be positive",
            "Copied: Player(number=34, name=Halil Ozel, team=Fenerbahce)",
            "Initials: H.I.O",
            "Read count: 2",
            "With default: Unknown",
            "Unparsable: null",
            "sum = (10, 6)",
            "10! = 3628800",
            "State: Error -> Network timeout",
            "Value: 75",
        ).forEach { assertContains(output, it) }
    }

    @Test
    fun `list shows every lesson`() {
        val lessons = run("list").lines().count { it.startsWith("- ") }
        assertEquals(45, lessons)
        assertEquals(41, run("run-all").lines().count { it.startsWith("======== ") })
    }

    @Test
    fun `an unknown lesson shows the list`() {
        val output = run("run", "nope")
        assertContains(output, "Unknown lesson key: nope")
        assertContains(output, "- hello-world")
    }

    @Test
    fun `interactive lessons read their input`() {
        assertContains(run("run", "when", input = "*"), "result = 60")
        assertContains(run("run", "when", input = "x"), "result = Invalid operator: x")
        assertContains(run("run", "if-else-if", input = "50\n80"), "Letter grade: BB")
        assertContains(run("run", "if-else-if", input = "fifty"), "Invalid input.")
        assertContains(run("run", "functions", input = "Hi\n1.5\n2"), "Sum of numbers: 3.5")
        assertContains(run("run", "input-output", input = "Ada\n36"), "I am 36 years old")
    }

    private fun run(vararg args: String, input: String = ""): String {
        val captured = ByteArrayOutputStream()
        val originalOut = System.out
        val originalIn = System.`in`
        System.setOut(PrintStream(captured, true, Charsets.UTF_8))
        System.setIn("$input\n".byteInputStream())
        try {
            lessonRunnerMain(arrayOf(*args))
        } finally {
            System.setOut(originalOut)
            System.setIn(originalIn)
        }
        return captured.toString(Charsets.UTF_8)
    }
}
