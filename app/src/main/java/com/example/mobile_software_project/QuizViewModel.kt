package com.example.mobile_software_project

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 퀴즈 결과 저장, 랭킹 계산, 마지막 플레이 데이터 관리 등을 담당하는 ViewModel.
 * 앱의 여러 화면에서 공유되는 핵심 데이터 로직을 제공한다.
 */
class QuizViewModel : ViewModel() {

    // 사용자가 지금까지 플레이한 모든 퀴즈 기록
    private val _quizResults = mutableStateListOf<QuizResult>()
    val quizResults: List<QuizResult> get() = _quizResults

    // 마지막으로 플레이한 퀴즈의 상세 데이터 (정답/오답 리스트 포함)
    var lastQuizResultData by mutableStateOf<QuizResultData?>(null)
        private set

    // 랭킹 화면에서 선택한 주제 필터
    var selectedTopic by mutableStateOf("")
        private set

    /**
     * 퀴즈가 끝날 때 호출되며,
     * - 기록을 저장하고
     * - 상세 결과를 lastQuizResultData 에 보관한다.
     */
    fun addQuizResult(resultData: QuizResultData) {
        val date = SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.getDefault()).format(Date())

        val resultRecord = QuizResult(
            score = resultData.finalScore,
            totalQuestions = resultData.totalQuestions,
            date = date,
            topic = resultData.topic
        )

        _quizResults.add(resultRecord)
        lastQuizResultData = resultData
    }

    /**
     * 전체 기록을 점수 순으로 정렬하여
     * (rank 번호, 기록 객체) 형태로 반환한다.
     */
    fun getRankingList(): List<Pair<Int, QuizResult>> {
        return _quizResults
            .sortedByDescending { it.score }
            .mapIndexed { index, result -> index + 1 to result }
    }

    /**
     * 마지막 플레이 결과의 현재 주제 내에서의 랭킹을 계산한다.
     * 동일 주제의 기록들만 골라 점수 높은 순으로 정렬한 뒤 순위를 반환.
     */
    fun getCurrentRank(): Int? {
        val currentTopic = lastQuizResultData?.topic ?: return null

        val topicResults = _quizResults.filter { it.topic == currentTopic }
        val sorted = topicResults.sortedByDescending { it.score }

        val currentScore = lastQuizResultData?.finalScore
        val index = sorted.indexOfFirst { it.score == currentScore }

        return if (index >= 0) index + 1 else null
    }

    /**
     * ResultScreen → Home 이동 시
     * 마지막 결과값을 초기화하기 위한 함수.
     */
    fun clearResult() {
        lastQuizResultData = null
    }

    /**
     * 랭킹 화면에서 필터링을 위한 주제 목록을 추출한다.
     * (중복 제거)
     */
    fun getTopics(): List<String> =
        _quizResults.map { it.topic }.distinct()

    /**
     * 랭킹 화면에서 사용자가 선택한 주제를 업데이트한다.
     */
    fun updateSelectedTopic(topic: String) {
        selectedTopic = topic
    }
}
