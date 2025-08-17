import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import android.widget.VideoView
import android.media.MediaPlayer
import androidx.compose.ui.unit.dp

@Composable
fun VideoAnimation(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    AndroidView(
        factory = { ctx ->
            VideoView(ctx).apply {
                setVideoURI(Uri.parse("android.resource://${ctx.packageName}/raw/cat"))
                setOnPreparedListener { mp: MediaPlayer ->
                    mp.isLooping = true
                    start()
                }
            }
        },
        modifier = modifier
    )
}
