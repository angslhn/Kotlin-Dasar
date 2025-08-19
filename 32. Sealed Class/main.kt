// Sealed Class

/**
    Sealed class (kelas tersegel) adalah kelas yang membatasi hierarki pewarisan, artinya:
    - Semua subclass/turunannya harus dideklarasikan di tempat yang sama (file yang sama).
    - Berguna untuk membuat struktur data terbatas yang sudah diketahui semua kemungkinannya saat compile-time.
*/

// Contoh:
sealed class Result {
    data class Success(val data: String) : Result()
    data class Error(val message: String, val code: Int) : Result()
    object Loading : Result()
}

// Penggunaan:
fun handleResult(result: Result) {
    when (result) {
        is Result.Success -> println("Data: ${result.data}")
        is Result.Error -> println("Error ${result.code}: ${result.message}")
        Result.Loading -> println("Loading...")
    }
}

// Contoh Nyata Di ViewModel
sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val user: User) : LoginState()
    data class Error(val exception: Throwable) : LoginState()
}

// Di ViewModel
val loginState = MutableStateFlow<LoginState>(LoginState.Idle)

// Di UI
loginState.collect { state ->
    when (state) {
        is LoginState.Idle -> showLoginForm()
        is LoginState.Loading -> showProgressBar()
        is LoginState.Success -> navigateToHome(state.user)
        is LoginState.Error -> showError(state.exception)
    }
}