package com.munaz.aiprotectta.ui.halaman

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.munaz.aiprotectta.R
import com.munaz.aiprotectta.navigasi.Nav
import com.munaz.aiprotectta.utils.DialogAlert
import com.munaz.aiprotectta.utils.testModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(navController: NavController) {
    Scaffold (
        topBar = {
        TopAppBar(title = {
            Text(text  = stringResource(R.string.app_name))
            },
            actions = {
                IconButton(onClick = { navController.navigate(Nav.About.route)}) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "Localized description"
                    )
                }
            },
          )
        }
    ){paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painterResource(id = R.drawable.logo1),
                contentDescription = "kampus",
                modifier = Modifier
                    .size(300.dp)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(40.dp)))

            GroupButton(navController)

//            NavButton("Mulai", Nav.Detections.route, navController)
//            NavButton("About", Nav.About.route, navController)
        }
    }
}

@Composable
fun NavButton(Text: String = "About", route: String, navController: NavController) {
    }


@Composable
private fun GroupButton (navController: NavController) {
    val openAlertDialog = remember { mutableStateOf(false)}
    val terdekripsi = remember { mutableStateOf(false)}
    val textTitle= remember {
        mutableStateOf("test")
    }
    val textDesc =remember {
        mutableStateOf("test")
    }
    VerifyModelIntegrity(title=textTitle, desc=textDesc, dek=terdekripsi)
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
    ){
        Button(onClick = {navController.navigate(Nav.Detections.route) },
            modifier= Modifier
                .padding(8.dp)
                .weight(1f)
                .height(150.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(text = "Mulai"
            )
        }
    }

    when{
        openAlertDialog.value -> {
            DialogAlert(onDismissRequest = {openAlertDialog.value=false},
                onConfirmation = {
                    if (terdekripsi.value){
                    }
                    openAlertDialog.value=false},
                dialogTitle = textTitle.value,
                dialogText = textDesc.value,
                icon = Icons.Default.Info)

        }
    }
}

@Composable
fun VerifyModelIntegrity(
    title: MutableState<String>,
    desc: MutableState<String>,
    dek: MutableState<Boolean>
) {
    val modelPath = "2.tflite"
    val contextt = LocalContext.current
    if (testModel(contextt,modelPath).isSuccess){
        title.value="Model sudah dapat di gunakan"
        desc.value= "Apakah anda yakin untuk mulai?"
        dek.value=true
    }else{
        title.value="Belum Di Dekripsi"
        desc.value= "Perlu untuk melakukan Dekripsi"
        dek.value=true
    }
}