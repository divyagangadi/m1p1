package viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import repository.AIRepository

class MainViewModel : ViewModel() {

    private val repository = AIRepository()

    val response = MutableLiveData<String>()

    val loading = MutableLiveData(false)

    fun askAI(prompt: String) {

        loading.value = true

        viewModelScope.launch {

            response.value = repository.askAI(prompt)

            loading.value = false

        }

    }

}