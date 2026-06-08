package uz.batir.testproject.login

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel
import uz.batir.testproject.domain.navigator.AppNavigator
import uz.batir.testproject.login.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModel()
    private val navigator: AppNavigator by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupEmailField()
        setupPasswordField()
        setupButtons()
        observeViewModel()
    }

    private fun setupEmailField() {
        binding.etEmail.addTextChangedListener(simpleWatcher {
            viewModel.onEmailChanged(it)
        })
    }

    private fun setupPasswordField() {
        binding.etPassword.addTextChangedListener(simpleWatcher {
            viewModel.onPasswordChanged(it)
        })
    }

    private fun setupButtons() {
        binding.btnLogin.setOnClickListener {
            navigator.openMainScreen(this)
        }
        binding.tvRegistration.isEnabled = false
        binding.tvForgotPassword.isEnabled = false

        binding.btnVk.setOnClickListener { openUrl("https://vk.com/") }
        binding.btnOk.setOnClickListener { openUrl("https://ok.ru/") }
    }

    private fun observeViewModel() {
        viewModel.isLoginEnabled.observe(this) { enabled ->
            binding.btnLogin.isEnabled = enabled
        }
        lifecycleScope.launch {
            viewModel.emailText.collect { sanitized ->
                if (binding.etEmail.text.toString() != sanitized) {
                    binding.etEmail.setText(sanitized)
                    binding.etEmail.setSelection(sanitized.length)
                }
            }
        }
    }

    private fun openUrl(url: String) {
        startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    }

    private fun simpleWatcher(onChanged: (String) -> Unit) = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
        override fun afterTextChanged(s: Editable?) {
            onChanged(s?.toString().orEmpty())
        }
    }
}
