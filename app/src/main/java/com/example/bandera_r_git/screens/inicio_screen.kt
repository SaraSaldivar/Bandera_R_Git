package com.example.bandera_r_git.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val blueR= Color(0xFF0033A0)

@Composable
fun LineaB(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color.White)
            .fillMaxHeight()
    )
}

@Composable
fun LineaA(modifier: Modifier= Modifier){
    Box(
        modifier=modifier
            .background(blueR)
            .fillMaxHeight()
    )
}
@Composable
fun LineaR(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color.Red)
            .fillMaxHeight()
    )
}
@Composable
fun BanderaInsana(modifier: Modifier = Modifier){
    Column (modifier = modifier.aspectRatio(3f / 2f).fillMaxWidth()){
        LineaB(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
        LineaA(
            modifier= Modifier
                .fillMaxWidth()
                .weight(1f)
        )
        LineaR(
            modifier= Modifier
                .fillMaxWidth()
                .weight(1f)
        )
    }
}
@Preview(showBackground = true, widthDp = 200, heightDp = 100 )
@Composable
fun ButtonText(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "Hola Papu",
            modifier = Modifier
                .clickable{/*TODO*/}
                .background(Color.Cyan)
                .border(0.8.dp, Color.Black)
                .padding(horizontal = 16.dp, vertical = 8.dp)


        )
    }
}