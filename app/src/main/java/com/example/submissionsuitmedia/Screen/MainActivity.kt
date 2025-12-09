package com.example.submissionsuitmedia.Screen

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.submissionsuitmedia.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.CheckBtn.setOnClickListener{
            val inputText = binding.PalindromeEditText.text.toString()

            if (inputText.isNotEmpty()){
                checkPalindrome(inputText)
            }else{
                binding.PalindromeTextLayout.error = "Palindrome cannot empty"
            }
        }

        binding.NextBtn.setOnClickListener{

            val takeNameUser = binding.NameEditText.text.toString()

            val intent = Intent(this,SecondScreen::class.java)

            intent.putExtra("USERNAME",takeNameUser)

            startActivity(intent)

        }


    }

    private fun checkPalindrome(inputText: String) {
        val cleanText = inputText.lowercase().replace("\\s".toRegex(),"")

        val isPalindrome = cleanText == cleanText.reversed()
        val message = if (isPalindrome) "isPalindrome" else "Not Palindrome"
        showToast(" $message")
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }


}