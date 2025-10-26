package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    // Launcher to start QuizActivity and receive score
    private val quizLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            // Get score from QuizActivity
            val score = result.data?.getIntExtra("SCORE", 0) ?: 0
            binding.pointsText.text = "$score Points"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initial points (optional)
        binding.pointsText.text = "0 Points"

        // Dashboard message
        binding.dashboardMessage.text = getString(R.string.dashboard_text)

        // Start Quiz button
        binding.startButton.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            quizLauncher.launch(intent)
        }
    }
}
