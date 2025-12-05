package com.example.mobile_software_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mobile_software_project.ui.theme.GameTheme

/**
 * 앱 전체의 네비게이션과 화면 구성을 담당하는 Activity.
 * QuizViewModel을 Activity 범위에서 공유해 각 화면에서 동일한 데이터를 사용하도록 함.
 */
class MainActivity : ComponentActivity() {

    // Activity 범위에서 ViewModel 생성 (퀴즈 결과를 저장하고 관리)
    private val quizViewModel by viewModels<QuizViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 효과음 재생을 위한 SoundManager 초기화
        val soundManager = SoundManager(this)

        setContent {

            // 화면 이동을 위한 NavController
            val navController = rememberNavController()

            // 앱 전체 테마 적용
            GameTheme {
                // 네비게이션 그래프 정의
                NavHost(navController, startDestination = "main") {

                    /**
                     * 메인 화면 (주제 선택 화면)
                     */
                    composable("main") {
                        MainScreen(
                            onSelectTopic = { topic ->
                                // 선택한 주제를 기반으로 퀴즈 화면으로 이동
                                navController.navigate("quiz/$topic")
                            }
                        )
                    }

                    /**
                     * 퀴즈 풀이 화면
                     * 선택된 topic을 route 인자로 받는다.
                     */
                    composable("quiz/{topic}") { backStack ->
                        val topic = backStack.arguments?.getString("topic") ?: ""

                        QuizScreen(
                            topic = topic,
                            soundManager = soundManager,
                            onFinish = { finalScore, incorrectList ->

                                // 전체 문제 수 가져오기
                                val totalQuestions = quizData[topic]?.size ?: 0

                                // 결과 데이터 생성
                                val quizResultData =
                                    QuizResultData(topic, finalScore, totalQuestions, incorrectList)

                                // ViewModel에 저장하여 다른 화면에서도 접근할 수 있게 함
                                quizViewModel.addQuizResult(quizResultData)

                                // 결과 화면으로 이동 (퀴즈 화면은 back stack에서 제거)
                                navController.navigate("result") {
                                    popUpTo("quiz/$topic") { inclusive = true }
                                }
                            }
                        )
                    }

                    /**
                     * 퀴즈 결과 화면
                     */
                    composable("result") {
                        val resultData = quizViewModel.lastQuizResultData

                        if (resultData == null) {
                            // 예외 상황: 데이터가 없을 때
                            Text("데이터 오류 발생")
                        } else {
                            ResultScreen(
                                topic = resultData.topic,
                                finalScore = resultData.finalScore,
                                totalQuestions = resultData.totalQuestions,
                                incorrectList = resultData.incorrectList,

                                // 오답 노트 버튼 클릭 시
                                onViewIncorrectNote = { list ->
                                    navController.navigate("incorrect_note")
                                },

                                // 랭킹 화면 이동
                                onViewRanking = {
                                    navController.navigate("ranking")
                                },

                                // 홈으로 이동 (퀴즈 결과 초기화 가능)
                                onGoHome = {
                                    navController.popBackStack("main", inclusive = false)
                                    quizViewModel.clearResult()
                                },
                            )
                        }
                    }

                    /**
                     * 오답 노트 화면
                     */
                    composable("incorrect_note") {
                        val resultData = quizViewModel.lastQuizResultData
                        val incorrectList = resultData?.incorrectList ?: emptyList()

                        IncorrectScreen(
                            incorrectList = incorrectList,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    /**
                     * 랭킹 화면
                     */
                    composable("ranking") {
                        RankingScreen(
                            rankingList = quizViewModel.getRankingList(),
                            topics = quizViewModel.getTopics(),
                            selectedTopic = quizViewModel.selectedTopic,
                            onTopicSelected = { quizViewModel.updateSelectedTopic(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
