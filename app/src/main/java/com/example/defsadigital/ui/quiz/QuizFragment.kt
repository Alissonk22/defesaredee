package com.example.defsadigital.ui.quiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.defsadigital.ContentRepository
import com.example.defsadigital.Quiz
import com.example.defsadigital.R
import com.example.defsadigital.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {

    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private lateinit var questionList: List<Quiz>
    private var currentQuestionIndex = 0
    private var score = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startQuiz()
    }

    private fun startQuiz() {
        score = 0
        currentQuestionIndex = 0
        questionList = ContentRepository.getQuizCompleto() // Pega as perguntas embaralhadas
        displayQuestion()
    }

    private fun displayQuestion() {
        // Habilita os botões e limpa o estado anterior
        binding.radiogroupOptions.clearCheck()
        for (i in 0 until binding.radiogroupOptions.childCount) {
            val radioButton = binding.radiogroupOptions.getChildAt(i) as RadioButton
            radioButton.isEnabled = true
            radioButton.setTextColor(ContextCompat.getColor(requireContext(), R.color.black)) // Cor padrão
        }
        binding.textFeedback.text = ""
        binding.buttonSubmitQuiz.text = "Confirmar Resposta"
        binding.buttonSubmitQuiz.setOnClickListener { checkAnswer() }

        // Carrega a pergunta atual
        val currentQuestion = questionList[currentQuestionIndex]
        binding.textQuizStatus.text = "Pergunta: ${currentQuestionIndex + 1}/${questionList.size} | Pontuação: $score"
        binding.textQuestion.text = currentQuestion.pergunta
        binding.radioOption1.text = currentQuestion.opcoes[0]
        binding.radioOption2.text = currentQuestion.opcoes[1]
        binding.radioOption3.text = currentQuestion.opcoes[2]
        binding.radioOption4.text = currentQuestion.opcoes[3]
    }

    private fun checkAnswer() {
        val selectedRadioButtonId = binding.radiogroupOptions.checkedRadioButtonId
        if (selectedRadioButtonId == -1) {
            binding.textFeedback.text = "Por favor, selecione uma resposta."
            return
        }

        for (i in 0 until binding.radiogroupOptions.childCount) {
            (binding.radiogroupOptions.getChildAt(i) as RadioButton).isEnabled = false
        }

        val selectedOption = view?.findViewById<RadioButton>(selectedRadioButtonId)
        val selectedAnswerIndex = binding.radiogroupOptions.indexOfChild(selectedOption)
        val correctAnswerIndex = questionList[currentQuestionIndex].resposta_correta

        if (selectedAnswerIndex == correctAnswerIndex) {
            score++
            binding.textFeedback.text = "Correto! ${questionList[currentQuestionIndex].feedback}"
            // CORRIGIDO: Usando nossa nova cor
            binding.textFeedback.setTextColor(ContextCompat.getColor(requireContext(), R.color.quiz_correct_color))
        } else {
            binding.textFeedback.text = "Incorreto. ${questionList[currentQuestionIndex].feedback}"
            // CORRIGIDO: Usando nossa nova cor
            binding.textFeedback.setTextColor(ContextCompat.getColor(requireContext(), R.color.quiz_incorrect_color))

            val correctRadioButton = binding.radiogroupOptions.getChildAt(correctAnswerIndex) as RadioButton
            // CORRIGIDO: Usando nossa nova cor
            correctRadioButton.setTextColor(ContextCompat.getColor(requireContext(), R.color.quiz_correct_color))
        }

        binding.textQuizStatus.text = "Pergunta: ${currentQuestionIndex + 1}/${questionList.size} | Pontuação: $score"
        binding.buttonSubmitQuiz.text = "Próxima Pergunta"
        binding.buttonSubmitQuiz.setOnClickListener { nextQuestion() }
    }

    private fun nextQuestion() {
        currentQuestionIndex++
        if (currentQuestionIndex < questionList.size) {
            displayQuestion()
        } else {
            showFinalResults()
        }
    }

    private fun showFinalResults() {
        binding.textQuestion.text = "Quiz Finalizado!"
        binding.radiogroupOptions.visibility = View.GONE
        binding.textQuizStatus.text = "Sua pontuação final: $score/${questionList.size}"

        val percentage = (score.toDouble() / questionList.size) * 100
        val finalMessage = when {
            percentage == 100.0 -> "Parabéns! Você domina as políticas de segurança!"
            percentage >= 70.0 -> "Excelente! Você demonstra um ótimo conhecimento das práticas de segurança."
            percentage >= 50.0 -> "Bom resultado. Reveja os tópicos para fortalecer alguns pontos."
            else -> "É importante revisar os treinamentos. A segurança da empresa depende de todos."
        }
        binding.textFeedback.text = finalMessage

        binding.buttonSubmitQuiz.text = "Tentar Novamente"
        binding.buttonSubmitQuiz.setOnClickListener {
            binding.radiogroupOptions.visibility = View.VISIBLE
            startQuiz()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}