package com.parikshapro.library.ui.nav.student


/**
 * Created by Niraj on 18-06-2026
 */
sealed class NavDirectionsStudentApp(val route: String) {
    object Terms : NavDirectionsStudentApp("student-terms/")

}