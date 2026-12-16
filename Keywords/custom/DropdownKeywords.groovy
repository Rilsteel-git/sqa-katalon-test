package custom

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class DropdownKeywords {
    @Keyword
    def selectFromDropdown(String testId, String optionText) {
        String root = "//*[@data-testid='${testId}']"

        TestObject toggle = byXpath(
            "dropdown-toggle-${testId}",
            "${root}//button[@aria-haspopup='listbox']"
        )
        TestObject option = byXpath(
            "dropdown-option-${testId}-${optionText}",
            "${root}//*[@role='option' and normalize-space(.)=\"${optionText}\"]"
        )
        TestObject listbox = byXpath(
            "dropdown-listbox-${testId}",
            "${root}//*[@role='listbox']"
        )

        try {
            if (!WebUI.waitForElementClickable(toggle, 10)) {
                throw new AssertionError("Dropdown '${testId}' tidak bisa diklik untuk memilih '${optionText}'")
            }
            WebUI.click(toggle)

            if (!WebUI.waitForElementVisible(option, 10)) {
                throw new AssertionError("Option '${optionText}' tidak ditemukan")
            }
            WebUI.click(option)

            String selectedText = WebUI.getText(toggle).trim()
            if (selectedText != optionText) {
                throw new AssertionError(
                    "Pilihan '${optionText}' tidak tampil pada toggle; tampil: '${selectedText}'"
                )
            }

            if (!WebUI.waitForElementNotVisible(listbox, 10)) {
                throw new AssertionError("Dropdown belum tertutup setelah memilih '${optionText}'")
            }
        } catch (AssertionError e) {
            throw e
        } catch (Exception e) {
            throw new AssertionError("Gagal memilih '${optionText}' dari dropdown '${testId}'", e)
        }
    }

    private TestObject byXpath(String name, String expression) {
        TestObject object = new TestObject(name)
        object.addProperty('xpath', ConditionType.EQUALS, expression)
        return object
    }
}
