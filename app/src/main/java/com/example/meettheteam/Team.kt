package com.example.meettheteam

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp

data class Member(
    val name: String,
    val matric: String,
    val interests: String,
    val goal: String,
    val photo: String,
    val bio: String ="",
    val role: String = "Team Member",
)

// EDIT THIS with your group's real details
val team = listOf(
    Member("Anyakora Ngozi Kamsiyochukwu", "23/2828", "IT specialist", "To become a certified IT specialist", "member1","Im a curious individual with a passion for technology, gaming, and discovering new things. I enjoy challenging myself, learning how things work, and exploring my creativity. My goal is to grow in the world of Information Technology, and become a successful IT professional. I’m always open to new experiences, new ideas, and opportunities to grow"),
    Member("Alozie Praise Somtochukwu", "24/3009", "Cyber security", "To become a security analyst", "member2","I’m a passionate and ambitious individual with an interest in technology, creativity, music, and business. I enjoy learning new things, exploring ideas, and challenging myself to become better every day. I’m someone who believes in growth, hard work, and making the most of every opportunity. As an Information Technology student, my goal is to develop my skills, explore new possibilities, and build a successful future for myself. I’m always willing to learn, meet new people, gain experience, and take on new challenges"),
    Member("Asiru Abdulhameed Opeyemi", "24/2826", "UI/UX design", "To become a skilled software developer", "member3","I'm someone who enjoys exploring new things, getting creative in the kitchen, and diving into the world of gaming.\n" +
            " Interests: Gaming and Cooking \n" +
            "Goal: To become a skilled Software Developer, build amazing applications, solve real-world problems, and turn creative ideas into reality.\n" +
            "Always learning, always improving, and always looking forward to what's next!"),
)

// Shows the photo from res/drawable, or an initial if it is not there yet
@Composable
fun Photo(member: Member, size: Dp, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    @Suppress("DiscouragedApi")
    val id = context.resources.getIdentifier(member.photo, "drawable", context.packageName)
    val shape = modifier.size(size).clip(CircleShape)
    if (id != 0) {
        Image(
            painter = painterResource(id),
            contentDescription = member.name,
            modifier = shape,
            contentScale = ContentScale.Crop,
        )
    } else {
        Box(
            modifier = shape.background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = member.name.take(1),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}
