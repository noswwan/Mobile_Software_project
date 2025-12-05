package com.example.mobile_software_project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 메인 화면: 사용자가 퀴즈 주제를 선택하는 UI.
 * 각 항목을 누르면 해당 주제 키를 onSelectTopic으로 전달한다.
 */
@Composable
fun MainScreen(onSelectTopic: (String) -> Unit) {

    // 주제 목록 정의: (주제 key) → (표시 이름, 이모지, 배경 그라데이션)
    val topics = listOf(
        "it" to Triple(
            "IT / 컴퓨터", "💻",
            Brush.horizontalGradient(listOf(Color(0xFFDDE7FF), Color(0xFFE9F0FF)))
        ),
        "history" to Triple(
            "역사", "📜",
            Brush.horizontalGradient(listOf(Color(0xFFFFE4D1), Color(0xFFFFF0E6)))
        ),
        "science2" to Triple(
            "과학 상식", "🔬",
            Brush.horizontalGradient(listOf(Color(0xFFDFFFD6), Color(0xFFEFFFF0)))
        ),
        "idiom" to Triple(
            "사자성어", "🀄",
            Brush.horizontalGradient(listOf(Color(0xFFE6E6FF), Color(0xFFF4F6FF)))
        )
    )

    // 전체 화면 배경 구성
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFEEF2FF), Color(0xFFFDFDFD))
                )
            )
            .padding(20.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {

            // 앱 제목
            Text(
                text = "QUIZ MASTER",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF3A4AA8),
                modifier = Modifier.padding(top = 20.dp)
            )

            // 안내 문구
            Text(
                text = "주제를 선택하세요!",
                fontSize = 18.sp,
                color = Color(0xFF555555)
            )

            Spacer(Modifier.height(10.dp))

            // 주제 버튼 리스트 렌더링
            topics.forEach { (key, triple) ->
                val (title, emoji, gradient) = triple

                // 개별 주제 항목 박스
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .clip(RoundedCornerShape(20.dp)) // 둥근 모서리 카드 형태
                        .background(gradient)
                        .clickable { onSelectTopic(key) } // 클릭 시 해당 주제로 이동
                        .padding(18.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(emoji, fontSize = 36.sp) // 주제 대표 이모지
                        Text(
                            text = title,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF333333)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}
