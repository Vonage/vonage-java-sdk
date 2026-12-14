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

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.vonage.client.Jsonable;
import com.vonage.client.messages.InboundMessage;
import com.vonage.client.messages.whatsapp.Location;
import com.vonage.client.messages.whatsapp.Reply;

/**
 * An inbound message received on the {@linkplain com.vonage.client.messages.Channel#RCS} channel.
 * {@linkplain InboundMessage#fromJson(String)} returns an instance of this class when the
 * {@code channel} is {@code rcs}, so you can check for it with {@code instanceof}.
 *
 * @since 9.16.0
 */
public class RcsInboundMessage extends InboundMessage {

	protected RcsInboundMessage() {}

	/**
	 * If {@linkplain #getMessageType()} is {@linkplain com.vonage.client.common.MessageType#REPLY},
	 * returns the suggested reply that the user tapped.
	 *
	 * @return The reply, or {@code null} if not applicable.
	 */
	@JsonIgnore
	public RcsReply getReply() {
		return whatsappReply != null ? Jsonable.fromJson(whatsappReply.toJson(), RcsReply.class) : null;
	}

	/**
	 * If {@linkplain #getMessageType()} is {@linkplain com.vonage.client.common.MessageType#LOCATION},
	 * returns the location that the user shared.
	 *
	 * @return The location, or {@code null} if not applicable.
	 */
	@JsonIgnore
	public RcsLocation getLocation() {
		return whatsappLocation != null ? Jsonable.fromJson(whatsappLocation.toJson(), RcsLocation.class) : null;
	}

	/**
	 * If {@linkplain #getMessageType()} is {@linkplain com.vonage.client.common.MessageType#IMAGE},
	 * returns the file name of the image.
	 *
	 * @return The image file name, or {@code null} if not applicable.
	 */
	@JsonIgnore
	public String getImageName() {
		return image != null ? image.getName() : null;
	}

	/**
	 * If {@linkplain #getMessageType()} is {@linkplain com.vonage.client.common.MessageType#AUDIO},
	 * returns the file name of the audio.
	 *
	 * @return The audio file name, or {@code null} if not applicable.
	 */
	@JsonIgnore
	public String getAudioName() {
		return audio != null ? audio.getName() : null;
	}

	/**
	 * If {@linkplain #getMessageType()} is {@linkplain com.vonage.client.common.MessageType#VIDEO},
	 * returns the file name of the video.
	 *
	 * @return The video file name, or {@code null} if not applicable.
	 */
	@JsonIgnore
	public String getVideoName() {
		return video != null ? video.getName() : null;
	}

	/**
	 * Returns the reply as a WhatsApp {@linkplain Reply}. This works for RCS messages, but
	 * {@linkplain Reply#getDescription()} is always {@code null}.
	 *
	 * @return The reply, or {@code null} if not applicable.
	 * @deprecated Use {@linkplain #getReply()} for RCS messages.
	 */
	@Deprecated
	@Override
	public Reply getWhatsappReply() {
		return super.getWhatsappReply();
	}

	/**
	 * Returns the location as a WhatsApp {@linkplain Location}. This works for RCS messages, but
	 * only the latitude and longitude are populated.
	 *
	 * @return The location, or {@code null} if not applicable.
	 * @deprecated Use {@linkplain #getLocation()} for RCS messages.
	 */
	@Deprecated
	@Override
	public Location getWhatsappLocation() {
		return super.getWhatsappLocation();
	}
}
