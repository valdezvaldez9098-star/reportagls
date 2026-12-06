package com.gls.reportagls.util

import com.gls.reportagls.domain.LatLng
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GeoTest {

    @Test
    fun distance_between_same_point_is_zero() {
        val point = LatLng(25.6625, -108.6289)
        assertEquals(0.0, distanceMeters(point, point), 0.001)
    }

    @Test
    fun distance_one_degree_of_latitude_is_about_111_km() {
        val distance = distanceMeters(LatLng(0.0, 0.0), LatLng(1.0, 0.0))
        assertEquals(111_195.0, distance, 500.0)
    }

    @Test
    fun distanceLabel_uses_meters_under_one_kilometer() {
        assertEquals("500 m", distanceLabel(500.0))
        assertTrue(distanceLabel(1_500.0).endsWith("km"))
    }
}
