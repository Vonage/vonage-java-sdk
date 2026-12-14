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

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;

/**
 * Represents the reply data in an inbound RCS message with message type {@code reply}.
 * This is sent when the user taps an {@linkplain RcsSuggestedReply}.
 *
 * @since 9.16.0
 */
public final class RcsReply extends JsonableBaseObject {
	private String id, title;

	RcsReply() {}

	/**
	 * The postback data of the suggested reply that was tapped, as set by
	 * {@linkplain RcsSuggestedReply.Builder#postbackData(String)}.
	 *
	 * @return The reply ID.
	 */
	@JsonProperty("id")
	public String getId() {
		return id;
	}

	/**
	 * The text displayed on the suggested reply that was tapped.
	 *
	 * @return The reply title.
	 */
	@JsonProperty("title")
	public String getTitle() {
		return title;
	}
}
