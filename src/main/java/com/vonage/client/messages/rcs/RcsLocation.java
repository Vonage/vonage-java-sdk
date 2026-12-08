/*
 *   Copyright 2025 Vonage
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 */
package com.vonage.client.messages.rcs;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;

/**
 * Represents the location shared by the user in an inbound RCS message with message type {@code location}.
 *
 * @since 9.16.0
 */
public final class RcsLocation extends JsonableBaseObject {
	private Double latitude, longitude;

	RcsLocation() {}

	/**
	 * Latitude of the location.
	 *
	 * @return The latitude, or {@code null} if absent.
	 */
	@JsonAlias("lat")
	@JsonProperty("latitude")
	public Double getLatitude() {
		return latitude;
	}

	/**
	 * Longitude of the location.
	 *
	 * @return The longitude, or {@code null} if absent.
	 */
	@JsonAlias("long")
	@JsonProperty("longitude")
	public Double getLongitude() {
		return longitude;
	}
}
