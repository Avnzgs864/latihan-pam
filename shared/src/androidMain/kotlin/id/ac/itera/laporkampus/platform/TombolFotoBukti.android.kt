package id.ac.itera.laporkampus.platform

import androidx.compose.runtime.Composable

@Composable
actual fun TombolFotoBukti(onFoto: (ByteArray?) -> Unit) = TombolFoto(onFoto)
