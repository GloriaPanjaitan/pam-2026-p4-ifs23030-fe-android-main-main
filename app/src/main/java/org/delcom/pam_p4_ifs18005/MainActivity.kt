package org.delcom.pam_p4_ifs18005

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dagger.hilt.android.AndroidEntryPoint
import org.delcom.pam_p4_ifs18005.ui.UIApp
import org.delcom.pam_p4_ifs18005.ui.theme.DelcomTheme
import org.delcom.pam_p4_ifs18005.ui.viewmodels.PlantViewModel
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val plantViewModel: PlantViewModel by viewModels()
    private val swordViewModel: SwordViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DelcomTheme {
                UIApp(
                    plantViewModel = plantViewModel,
                    swordViewModel = swordViewModel
                )
            }
        }
    }
}