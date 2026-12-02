
package com.example.doctorappointment.core.model

import com.google.firebase.database.PropertyName
import java.io.Serializable

data class DoctorModel(
    @get:PropertyName("Address") @set:PropertyName("Address") var Address: String = "",
    @get:PropertyName("Biography") @set:PropertyName("Biography") var Biography: String = "",
    @get:PropertyName("Id") @set:PropertyName("Id") var Id: Int = 0,
    @get:PropertyName("Name") @set:PropertyName("Name") var Name: String = "",
    @get:PropertyName("Picture") @set:PropertyName("Picture") var Picture: String = "",
    @get:PropertyName("Special") @set:PropertyName("Special") var Special: String = "",
    @get:PropertyName("Expriense") @set:PropertyName("Expriense") var Expriense: Int = 0,
    @get:PropertyName("Location") @set:PropertyName("Location") var Location: String = "",
    @get:PropertyName("Mobile") @set:PropertyName("Mobile") var Mobile: String = "",
    @get:PropertyName("Patiens") @set:PropertyName("Patiens") var Patients: String = "",
    @get:PropertyName("Rating") @set:PropertyName("Rating") var Rating: Double = 0.0,
    @get:PropertyName("Site") @set:PropertyName("Site") var Site: String = ""
) : Serializable