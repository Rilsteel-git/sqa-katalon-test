package custom

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration

class LoginDataDriven {
    @Keyword
    def runLoginDataDriven(String csvPath) {
        File csvFile = new File(csvPath)
        if (!csvFile.isAbsolute()) {
            csvFile = new File(RunConfiguration.getProjectDir(), csvPath)
        }
        if (!csvFile.isFile()) {
            throw new IllegalArgumentException("CSV tidak ditemukan: ${csvFile.absolutePath}")
        }

        List<String> report = []
        List<String> lines = csvFile.readLines('UTF-8')
        LoginHelper loginHelper = new LoginHelper()

        lines.eachWithIndex { String line, int index ->
            if (line.trim().isEmpty()) {
                return
            }

            List<String> fields = line.split(',', -1).collect { it.trim() }
            if (fields == ['username', 'password', 'expectedResult']) {
                return
            }

            if (fields.size() != 3) {
                report << "Baris ${index + 1}: data error, seharusnya 3 field tetapi ada ${fields.size()}"
                return
            }

            String username = fields[0]
            String password = fields[1]
            String expected = fields[2]
            String actual = loginHelper.attemptLogin(username, password)

            if (actual != expected) {
                report << "${username}: expected ${expected}, actual ${actual}"
            }
        }

        if (!report.isEmpty()) {
            throw new RuntimeException("Login data report:\n- " + report.join('\n- '))
        }
    }
}
