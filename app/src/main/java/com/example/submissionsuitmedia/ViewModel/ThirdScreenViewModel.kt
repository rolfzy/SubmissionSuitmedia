package com.example.submissionsuitmedia.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.submissionsuitmedia.Api.RetrofitClient
import com.example.submissionsuitmedia.Data.UserData
import kotlinx.coroutines.launch

class ThirdScreenViewModel : ViewModel() {

    private val _listUser = MutableLiveData<List<UserData>>()
    val listUser: LiveData<List<UserData>> = _listUser


    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    private val _isEmpty = MutableLiveData<Boolean>()
    val isEmpty: LiveData<Boolean> = _isEmpty

    private var currentPage = 1
    private var isLastPage = false
    private var perPage = 4

    private val allUsers = ArrayList<UserData>()

    init {
        getData(isRefresh = true)
    }

    fun getData(isRefresh : Boolean){

        if (_isLoading.value == true || (isLastPage && !isRefresh))return

        _isLoading.value = true

        if (isRefresh){
            currentPage = 1
            isLastPage = false
            allUsers.clear()
        }
        viewModelScope.launch{
            try{
                val response = RetrofitClient.instance.getUsers(currentPage,perPage)
                val newData = response.data

                if (newData.isEmpty()){
                    isLastPage =true
                    if (isRefresh){
                        _isEmpty.value = true
                    }
                }else{
                    _isEmpty.value = false

                    allUsers.addAll(newData)

                    _listUser.value = allUsers

                    if (newData.size < perPage){
                        isLastPage = true
                    }else{
                        currentPage++
                    }
                }
            }catch (e:Exception){
                _errorMessage.value = e.message
            }finally {
                _isLoading.value = false
            }
        }

    }

}