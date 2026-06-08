package uz.batir.testproject.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class LoginViewModel : ViewModel() {

    private val _isLoginEnabled = MutableLiveData(false)
    val isLoginEnabled: LiveData<Boolean> = _isLoginEnabled

    private val _emailText = MutableStateFlow("")
    val emailText: StateFlow<String> = _emailText.asStateFlow()

    private var currentEmail = ""
    private var currentPassword = ""

    fun onEmailChanged(raw: String) {
        val sanitized = raw.filterNot { it.isCyrillic() }
        _emailText.value = sanitized
        currentEmail = sanitized
        updateLoginState()
    }

    fun onPasswordChanged(password: String) {
        currentPassword = password
        updateLoginState()
    }

    private fun updateLoginState() {
        _isLoginEnabled.value = isValidEmail(currentEmail) && currentPassword.isNotEmpty()
    }

    private fun isValidEmail(email: String) = EMAIL_REGEX.matches(email)

    private fun Char.isCyrillic() = this in 'А'..'я' || this == 'ё' || this == 'Ё'

    companion object {
        private val EMAIL_REGEX = Regex("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$")
    }
}