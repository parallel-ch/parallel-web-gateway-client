/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.apache.guacamole.rest.connection;

/**
 * Kleine Hilfsklasse für die Timeout-Response.
 */
public class TimeoutInfo {

    /**
     * Empfangs-Timeout in Milisekunden.
     * Wenn nach dieser Zeit keine Kommunikation zwischen Client (Browser) und Webserver stattfindet,
     * wird die Verbindung unterbrochen.
     */
    private int receiveTimeout;

    /**
     * Schwellwert für unstabile Verbindung in Milisekunden.
     * Wenn nach dieser Zeit keine Kommunikation zwischen Client (Browser) und Webserver stattfindet,
     * wird die Warnung einer unstabilen Verbindung angezeigt
     */
    private int unstableThreshold;

    /**
     * Erzeugt ein neues TimeoutInfo Objekt mit den entsprechenden Werten.
     *
     * @param receiveTimeout
     *     Empfangs-Timeout in Milisekunden
     *
     * @param unstableThreshold
     *     Schwellwert für unstabile Verbindung in Milisekunden.
     */
    public TimeoutInfo(int receiveTimeout, int unstableThreshold) {
        this.receiveTimeout = receiveTimeout;
        this.unstableThreshold = unstableThreshold;
    }

    /**
     * Erzeugt ein neues TimeoutInfo Objekt mit den entsprechenden Werten.
     *
     * @param timeout
     *     Empfangs-Timeout in Milisekunden
     *
     */
    public TimeoutInfo(int timeout) {
        this(timeout, 1500);
    }

    /**
     * Erzeugt ein neues TimeoutInfo Objekt.
     *
     */
    public TimeoutInfo() {
        this(15000, 1500);
    }

    /**
     * Gibt das Empfangs-Timeout zurück.
     *
     * @return Empfangs-Timeout in Milisekunden
     */
    public int getReceiveTimeout() {
        return receiveTimeout;
    }

    /**
     * Setzt das Empfangs-Timeout.
     *
     * @param receiveTimeout Empfangs-Timeout in Milisekunden
     */
    public void setReceiveTimeout(int receiveTimeout) {
        this.receiveTimeout = receiveTimeout;
    }

    /**
     * Gibt den Schwellwert für unstabile Verbindung zurück.
     *
     * @return Schwellwert für unstabile Verbindung in Milisekunden
     */
    public int getunstableThreshold() {
        return unstableThreshold;
    }

    /**
     * Setzt den Schwellwert für unstabile Verbindung.
     *
     * @param unstableThreshold Schwellwert für unstabile Verbindung in Milisekunden.
     */
    public void setUnstableThreshold(int unstableThreshold) {
        this.unstableThreshold = unstableThreshold;
    }
}
