/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.state;

import com.onibex.sapavro.consumer.kafka.state.State;
import org.apache.commons.lang3.time.DateUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Date;

public class StateTest {

    private State state;

    @BeforeEach
    public void setUp() {
        state = new State();
    }

    @Test
    public void testCheckTopics_FirstTimeTopic() {
        String topicName = "newTopic";

        // Cuando se llama por primera vez, debería añadir la entrada y devolver false.
        Boolean result = state.checkTopics(topicName);
        assertFalse(result, "Debería ser false al verificar un nuevo tópico");
    }

    @Test
    public void testCheckTopics_TopicWithinLimit() {
        String topicName = "existingTopic";

        // Simulamos agregar un tópico con una fecha dentro del límite de una hora.
        state.checkTopics(topicName); // Se añade por primera vez.

        // La segunda vez debería devolver true si la fecha está dentro del límite.
        Boolean result = state.checkTopics(topicName);
        assertTrue(result, "Debería ser true al verificar un tópico dentro del límite de una hora");
    }

    @Test
    public void testCheckTopics_TopicAfterLimit() throws InterruptedException {
        String topicName = "oldTopic";

        // Simulamos añadir el tópico.
        state.checkTopics(topicName);

        // Ahora hacemos que el código lo vuelva a añadir internamente
        // Simulamos que ha pasado más de una hora para que se actualice la fecha.
        Thread.sleep(2000);  // Simula un paso de tiempo (opcional para pruebas rápidas)
        Date oldDate = DateUtils.addHours(new Date(), -2);

        // Reemplazamos la fecha del tópico para que sea más antigua y esté fuera del límite.
        state.topics.replace(topicName, oldDate);

        // Al chequear de nuevo, el código debería actualizar la fecha y devolver false.
        Boolean result = state.checkTopics(topicName);
        assertFalse(result, "Debería ser false ya que la fecha está fuera del límite de una hora");
    }

    @Test
    public void testCheckSinks_FirstTimeSink() {
        String sinkName = "newSink";

        // Cuando se llama por primera vez, debería añadir la entrada y devolver false.
        Boolean result = state.checkSinks(sinkName);
        assertFalse(result, "Debería ser false al verificar un nuevo sink");
    }

    @Test
    public void testCheckSinks_SinkWithinLimit() {
        String sinkName = "existingSink";

        // Simulamos agregar un sink con una fecha dentro del límite de una hora.
        state.checkSinks(sinkName); // Se añade por primera vez.

        // La segunda vez debería devolver true si la fecha está dentro del límite.
        Boolean result = state.checkSinks(sinkName);
        assertTrue(result, "Debería ser true al verificar un sink dentro del límite de una hora");
    }

    @Test
    public void testCheckSinks_SinkAfterLimit() throws InterruptedException {
        String sinkName = "oldSink";

        // Simulamos añadir el sink.
        state.checkSinks(sinkName);

        // Simulamos que ha pasado más de una hora para que el sink esté fuera del límite.
        Thread.sleep(2000); // Simula un paso de tiempo (opcional para pruebas rápidas)
        Date oldDate = DateUtils.addHours(new Date(), -2);

        // Reemplazamos la fecha del sink para simular que es más antigua.
        state.sinks.replace(sinkName, oldDate);

        // Al chequear de nuevo, el código debería actualizar la fecha y devolver false.
        Boolean result = state.checkSinks(sinkName);
        assertFalse(result, "Debería ser false ya que la fecha está fuera del límite de una hora");
    }
}
