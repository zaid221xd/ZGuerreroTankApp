package com.zaid221.tank.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zaid221.tank.ui.theme.Blue40
import com.zaid221.tank.ui.theme.Blue95
import com.zaid221.tank.ui.theme.Cyan60
import com.zaid221.tank.ui.theme.TankTheme

@Composable
fun Header(

){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top=10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column() {
            Text(
                text="Tankr",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Blue40
            )
            Text(
                text="Monitor de Tinaco",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(15.dp))
                .background(Blue95),
            contentAlignment = Alignment.Center
        ){
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(Cyan60)
            )
        }
    }
}

@Preview
@Composable
fun HeaderPreview(){
    TankTheme {
        Header()
    }
}