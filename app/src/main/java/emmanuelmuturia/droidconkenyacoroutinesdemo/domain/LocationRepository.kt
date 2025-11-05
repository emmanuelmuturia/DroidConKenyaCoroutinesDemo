package emmanuelmuturia.droidconkenyacoroutinesdemo.domain

import android.location.Location
import kotlinx.coroutines.flow.Flow

interface LocationRepository {

    fun getLiveLocation(interval: Long): Flow<Location>

}