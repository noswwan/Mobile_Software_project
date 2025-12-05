package com.example.mobile_software_project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.io.Serializable

/**
 * 오답 노트에 들어가는 개별 문제 데이터 클래스.
 * - 사용자가 어떤 문제를 틀렸는지 기록하기 위한 구조.
 */
data class IncorrectQuestion(
    val question: String,
    val correctAnswer: String,
    val selectedOption: String
) : Serializable

/**
 * 랭킹 및 기록 화면에서 사용되는 퀴즈 결과 데이터.
 * - 점수, 문제 수, 날짜, 주제를 저장한다.
 */
data class QuizResult(
    val score: Int,
    val totalQuestions: Int,
    val date: String,
    val topic: String
) : Serializable

/**
 * QuizScreen → ResultScreen 전달 시 사용하는 상세 결과 데이터.
 * - 오답 리스트까지 포함해 한 번에 전달하기 위한 구조.
 */
data class QuizResultData(
    val topic: String,
    val finalScore: Int,
    val totalQuestions: Int,
    val incorrectList: List<IncorrectQuestion>
) : Serializable

/**
 * 재사용 가능한 버튼(처음으로 돌아가기 등)
 */
@Composable
fun NextButton(onClick: () -> Unit, text: String) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(60.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF6A90FF),
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
    ) {
        Text(text = text, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

/**
 * 퀴즈 종료 후 표시되는 결과 화면.
 * - 점수 요약 카드
 * - 오답 노트 이동
 * - 랭킹 확인 버튼
 * - 처음 화면으로 버튼
 */
@Composable
fun ResultScreen(
    topic: String,
    finalScore: Int,
    totalQuestions: Int,
    incorrectList: List<IncorrectQuestion>,
    onViewIncorrectNote: (list: List<IncorrectQuestion>) -> Unit,
    onViewRanking: () -> Unit,
    onGoHome: () -> Unit,
) {
    // 현재 결과를 기반으로 기록 객체 생성 (랭킹 화면에서 사용)
    val gameResult = QuizResult(
        score = finalScore,
        totalQuestions = totalQuestions,
        date = SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.getDefault()).format(Date()),
        topic = topic
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FC))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Finished! 🎉",
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF323A4B),
            modifier = Modifier.padding(top = 40.dp, bottom = 20.dp)
        )

        // 점수 요약 카드
        ScoreCard(finalScore, totalQuestions, topic)

        Spacer(modifier = Modifier.height(40.dp))

        // 오답 노트 이동 카드
        ResultActionCard(
            text = "오답 노트 (${incorrectList.size}개)",
            icon = "📝",
            description = "틀린 문제를 학습해보세요.",
            gradient = Brush.horizontalGradient(listOf(Color(0xFFE6E6FF), Color(0xFFF4F6FF))),
            onClick = {
                if (incorrectList.isNotEmpty()) {
                    onViewIncorrectNote(incorrectList)
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 랭킹 확인 카드
        ResultActionCard(
            text = "내 랭킹 확인",
            icon = "🏆",
            description = "랭킹을 확인할 수 있어요.",
            gradient = Brush.horizontalGradient(listOf(Color(0xFFFFE4D1), Color(0xFFFFF0E6))),
            onClick = { onViewRanking() }
        )

        Spacer(modifier = Modifier.weight(1f))

        // 처음 화면으로 돌아가기 버튼
        NextButton(onClick = onGoHome, text = "처음으로")
    }
}

/**
 * 점수 정보(정답/오답 갯수 포함)를 보여주는 카드 UI.
 */
@Composable
fun ScoreCard(finalScore: Int, totalQuestions: Int, topic: String) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(30.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(text = "${topic.uppercase()} 퀴즈", color = Color(0xFF676F87), fontSize = 18.sp)
            Text(text = "최종 점수", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)

            Text(
                text = "$finalScore / $totalQuestions",
                fontSize = 50.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF6A90FF)
            )

            // 정답 / 오답 요약 보여주기
            Text(
                text = "정답: ${finalScore}개, 오답: ${totalQuestions - finalScore}개",
                fontSize = 18.sp,
                color = Color(0xFF323A4B)
            )
        }
    }
}

/**
 * 결과 화면에 사용되는 공용 액션 카드 (오답 노트 / 랭킹 이동 카드)
 */
@Composable
fun ResultActionCard(
    text: String,
    icon: String,
    description: String,
    gradient: Brush,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(gradient)
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = icon, fontSize = 28.sp, modifier = Modifier.padding(end = 15.dp))

                Column {
                    Text(text = text, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF323A4B))

                    if (description.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = description, fontSize = 14.sp, color = Color(0xFF666666))
                    }
                }
            }
        }
    }
}
