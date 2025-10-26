package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityQuizBinding


class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding

    private val questions = listOf(
        Question(1, "What is the capital of Bangladesh?", listOf("Dhaka", "Chittagong", "Khulna", "Sylhet"), 0),
        Question(2, "Where is National Polytechnic Institute?", listOf("Mirpur", "Dhamrai", "Aricha", "Manikganj"), 3),
        Question(3, "Which programming language is used for Android development?", listOf("Java", "Kotlin", "Python", "C++"), 1),
        Question(4, "In which year did Bangladesh gain independence?", listOf("1952", "1971", "1965", "1980"), 1),
        Question(5, "Who is the national poet of Bangladesh?", listOf("Kazi Nazrul Islam", "Rabindranath Tagore", "Jasimuddin", "Michael Madhusudan Dutt"), 0),
        Question(6, "What is the national flower of Bangladesh?", listOf("Water Lily", "Rose", "Tulip", "Sunflower"), 0),
        Question(7, "What is the national animal of Bangladesh?", listOf("Royal Bengal Tiger", "Elephant", "Deer", "Peacock"), 0),
        Question(8, "What is the national fruit of Bangladesh?", listOf("Jackfruit", "Mango", "Banana", "Litchi"), 0),
        Question(9, "Which district is famous for mango production in Bangladesh?", listOf("Rajshahi", "Khulna", "Sylhet", "Rangpur"), 0),
        Question(10, "Which river is the longest in Bangladesh?", listOf("Padma", "Jamuna", "Meghna", "Brahmaputra"), 1),
        Question(11, "What is the national fish of Bangladesh?", listOf("Rui", "Hilsa", "Pangas", "Tilapia"), 1),
        Question(12, "Which is the largest sea beach in the world?", listOf("Kuakata", "Cox’s Bazar", "Patenga", "Saint Martin’s"), 1),
        Question(13, "When is International Mother Language Day observed?", listOf("21st February", "26th March", "16th December", "14th April"), 0),
        Question(14, "Which city is known as the ‘City of Mosques’?", listOf("Sylhet", "Dhaka", "Rajshahi", "Chattogram"), 1),
        Question(15, "What is the currency of Bangladesh?", listOf("Rupee", "Taka", "Dollar", "Rial"), 1)
    )

    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadQuestion()

        binding.nextButton.setOnClickListener {
            val selectedId = binding.answersBtn.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedButton = findViewById<RadioButton>(selectedId)
                val answerIndex = binding.answersBtn.indexOfChild(selectedButton)

                if (answerIndex == questions[currentIndex].correctAnswerIndex) {
                    score++
                }

                currentIndex++

                if (currentIndex < questions.size) {
                    loadQuestion()
                } else {
                    // Send score back to DashboardActivity
                    val resultIntent = Intent()
                    resultIntent.putExtra("SCORE", score)
                    setResult(RESULT_OK, resultIntent)
                    Toast.makeText(this, "Quiz Finished! Score: $score/${questions.size}", Toast.LENGTH_LONG).show()
                    finish()
                }
            } else {
                Toast.makeText(this, "Please select an answer!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadQuestion() {
        val question = questions[currentIndex]
        binding.question1.text = question.questionText
        binding.option1.text = question.options[0]
        binding.option2.text = question.options[1]
        binding.option3.text = question.options[2]
        binding.option4.text = question.options[3]
        binding.answersBtn.clearCheck()
    }
}
