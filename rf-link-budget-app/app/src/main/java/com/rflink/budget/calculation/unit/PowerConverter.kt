package com.rflink.budget.calculation.unit

object PowerConverter {

    fun dbmToWatts(dbm: Double): Double {
        return kotlin.math.pow(10.0, (dbm - 30.0) / 10.0)
    }

    fun wattsToDbm(watts: Double): Double {
        return 30.0 + 10.0 * kotlin.math.log10(watts)
    }

    fun dbmToMilliwatts(dbm: Double): Double {
        return kotlin.math.pow(10.0, dbm / 10.0)
    }

    fun milliwattsToDbm(mw: Double): Double {
        return 10.0 * kotlin.math.log10(mw)
    }

    fun dbToLinear(db: Double): Double {
        return kotlin.math.pow(10.0, db / 10.0)
    }

    fun linearToDb(linear: Double): Double {
        return 10.0 * kotlin.math.log10(linear)
    }

    fun dbwToDbm(dbw: Double): Double {
        return dbw + 30.0
    }

    fun dbmToDbw(dbm: Double): Double {
        return dbm - 30.0
    }

    fun dbiToDbd(dbi: Double): Double {
        return dbi - 2.15
    }

    fun dbdToDbi(dbd: Double): Double {
        return dbd + 2.15
    }

    fun wavelengthMeters(frequencyMHz: Double): Double {
        return 300.0 / frequencyMHz
    }
}
