package com.example.submissionsuitmedia.Screen

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.submissionsuitmedia.databinding.SecondScreenBinding

class SecondScreen() : AppCompatActivity() {
    private lateinit var binding: SecondScreenBinding
    private var resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            val selectedName = result.data?.getStringExtra("SELECTED_NAME")
            binding.SelectedUser.text = selectedName
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = SecondScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val receivedName = intent.getStringExtra("USERNAME")

        binding.username.text = "$receivedName"

        binding.btnChoose.setOnClickListener {
            val intent = Intent(this@SecondScreen, ThirdScreen::class.java)
            resultLauncher.launch(intent)

        }
    }

}