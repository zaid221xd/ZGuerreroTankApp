package com.zaid221.tank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zaid221.tank.components.Header
import com.zaid221.tank.components.TankCard
import com.zaid221.tank.data.RetrofitInstance
import com.zaid221.tank.data.TankInfo
import com.zaid221.tank.data.TankService
import com.zaid221.tank.ui.theme.Blue40
import com.zaid221.tank.ui.theme.Blue90
import com.zaid221.tank.ui.theme.Blue95
import com.zaid221.tank.ui.theme.Cyan60
import com.zaid221.tank.ui.theme.TankTheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TankTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TankScreen(innerPadding)
                }
            }
        }
    }
}

@Composable
fun TankScreen(
    innerPadding : PaddingValues = PaddingValues(10.dp)
){
    var tankInfo by remember {
        mutableStateOf<TankInfo?>(null)
    }

    LaunchedEffect(true) {
        try{
            val tankService = RetrofitInstance.retrofitInstance.create(TankService::class.java)
            tankInfo = tankService.getTankInfo("22222222-2222-4222-8222-000000000008")
        }catch(e: Exception){
            println(e.toString())
        }
    }
    val waterLevel = ((tankInfo?.percentage?.toDouble())?.div(100))?: 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors= listOf(Blue95, Color.White)
                )
            )
            .padding(innerPadding)
            .padding(20.dp)
    ) {
        // Header
        Header()

        // Tank Card
        TankCard(level=waterLevel, percentage=tankInfo?.percentage?: 0.0)

        // Stat Row
        Row(
            modifier=Modifier.fillMaxWidth().padding(top=20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        )
        {
            // Tarjeta Flujo
            Card(
                modifier=Modifier.weight(1f),
                colors= CardDefaults.cardColors(
                    containerColor=Color.White
                ),
                elevation= CardDefaults.cardElevation(
                    defaultElevation=5.dp
                ),
                shape = RoundedCornerShape(20.dp)
            )
            {
                Column(
                    modifier=Modifier.padding(20.dp)
                ) {
                    Text(
                        text="Flujo",
                        fontSize=12.sp,
                        fontWeight= FontWeight.Medium,
                        color=MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text="12 L / min",
                        fontSize=18.sp,
                        fontWeight=FontWeight.Bold,
                        color= Blue40
                    )
                }
            }

            // Tarjeta Estado
            Card(
                modifier=Modifier.weight(1f),
                colors= CardDefaults.cardColors(
                    containerColor=Color.White
                ),
                elevation= CardDefaults.cardElevation(
                    defaultElevation=5.dp
                ),
                shape = RoundedCornerShape(20.dp)
            )
            {
                Column(
                    modifier=Modifier.padding(20.dp)
                ) {
                    Text(
                        text="Estado",
                        fontSize=12.sp,
                        fontWeight= FontWeight.Medium,
                        color=MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text="Estable",
                        fontSize=18.sp,
                        fontWeight=FontWeight.Bold,
                        color= Blue40
                    )
                }
            }
        }

        // Pump Card
        Card(
            colors= CardDefaults.cardColors(
                containerColor=Color.White
            ),
            elevation=CardDefaults.cardElevation(
                defaultElevation=5.dp
            ),
            modifier=Modifier.padding(top=20.dp,bottom=20.dp)
        )
        {
            Row(
                modifier=Modifier.fillMaxWidth().padding(20.dp)
            )
            {
                Column(
                    modifier=Modifier.weight(1f)
                ) {
                    Text(
                        text="Bomba de Agua",
                        fontSize=16.sp,
                        fontWeight=FontWeight.SemiBold,
                        color=Blue40
                    )
                    Text(
                        text="Apagado",
                        fontSize=13.sp,
                        color=MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked=true,
                    onCheckedChange={},
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = Cyan60,
                        checkedBorderColor = Cyan60,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Blue90,
                        uncheckedBorderColor = Blue90
                    )
                )
            }
        }

        // Consultar info Button
        val scope = rememberCoroutineScope()
        Button(
            onClick={
                scope.launch {
                    try{
                        val tankService = RetrofitInstance.retrofitInstance.create(TankService::class.java)
                        tankInfo = tankService.getTankInfo("22222222-2222-4222-8222-000000000008")
                    }catch(e: Exception){
                        println(e.toString())
                    }
                }
            },
            modifier=Modifier.fillMaxWidth().height(50.dp),
            shape=RoundedCornerShape(20.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation=2.dp
            )
        ) {
            Text(
                text="Consultar Información"
            )
        }

        // Para tiempo real es mejor Websocket
        // Esto es HTTP Pooling
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun TankScreenPreview(){
    TankTheme(){
        TankScreen()
    }
}