package com.example.gamenews.data

import com.example.gamenews.model.Giveaway
import com.example.gamenews.model.orNullIfNotAvailable
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class GiveawayJsonTest {

    @Test
    fun giveawayDecodesApiFieldsAndNotAvailableValues() {
        val body = """
            [{"id":1482,"title":"Will Glow the Wisp","worth":"N/A","end_date":"N/A",
              "open_giveaway_url":"https://www.gamerpower.com/open/x","users":13210,
              "open_giveaway":"https://www.gamerpower.com/open/x"},
             {"id":7,"title":"Minimal"}]
        """
        val giveaways = GiveawayRepository.json.decodeFromString<List<Giveaway>>(body)

        assertEquals("https://www.gamerpower.com/open/x", giveaways[0].openGiveawayUrl)
        assertEquals(13210, giveaways[0].users)
        assertNull(giveaways[0].worth.orNullIfNotAvailable())
        assertNull(giveaways[0].endDate.orNullIfNotAvailable())
        assertNull(giveaways[1].users)
        assertEquals("$2.99", "$2.99".orNullIfNotAvailable())
    }
}
