# Change Log
All notable changes to this project will be documented in this file.
This project adheres to [Semantic Versioning](http://semver.org/).

# [9.16.1]
- Add `subscriptionMode` to `ConnectRequest` to allow Audio Connector to use the
publish-only mode.

# [9.16.0]
- Messages: `InboundMessage.fromJson(String)` now returns an `RcsInboundMessage` (a subclass of `InboundMessage`) when the `channel` is `rcs`. Existing code is unaffected, because the declared return type and all existing getters are unchanged ([#642](https://github.com/Vonage/vonage-java-sdk/issues/642))
- Messages: Added `RcsInboundMessage.getReply()` returning the new `RcsReply`, for inbound RCS suggested reply taps
- Messages: Added `RcsInboundMessage.getLocation()` returning the new `RcsLocation`, for inbound RCS shared locations
- Messages: Added `getImageName()`, `getAudioName()` and `getVideoName()` to `RcsInboundMessage`
- Messages: Deprecated `getWhatsappReply()` and `getWhatsappLocation()` on `RcsInboundMessage` in favour of `getReply()` and `getLocation()`. They continue to work on RCS messages for the rest of 9.x
- Messages: Clarified that `InboundMessage.getButton()` applies to both WhatsApp and RCS

# [9.15.1]
- Fixed `DynamicEndpoint` keeping per-request state (`cachedRequestBodyString`, `cachedRequestBody`) in instance fields shared by all callers of a client. Concurrent requests could be sent with another request's body, or have a response written into another caller's request object. Request state is now passed explicitly to response parsing. Added `AbstractMethod.parseResponse(HttpResponse, REQ)`, which by default delegates to the existing `parseResponse(HttpResponse)`, so subclasses are unaffected

# [9.15.0]
- Voice: Added `returnCpsOnStarted` to `Call.Builder` (`return_cps_on_started`) to request calls per second (CPS) usage and limit data in the `started` event webhook
- Voice: Added `getCpsRegionUsage()`, `getCpsGlobalUsage()` and `getCpsLimit()` to `EventWebhook` for the new `started` event CPS fields
- Dependencies: Bumped Jackson from 2.22.0 to 2.22.2 to address `jackson-databind` security advisories (GHSA-q4xh-88c3-wmh7, GHSA-gx83-3vf8-gh7j, GHSA-wjgm-6hv5-3cvf, GHSA-vvgp-rfg2-7rr6, GHSA-5gvw-p9qm-jgwh, GHSA-5jmj-h7xm-6q6v)

# [9.14.0]
- Auth: Added public `RequestSigning.verifyRequestSignature(InputStream, String, Map, String, HashType)` overload, so callers can verify signed callbacks (e.g. SMS) using a non-MD5 algorithm such as `HMAC_SHA256`. Previously the only publicly accessible overload was hardcoded to `HashType.MD5` and the algorithm-aware overload was package-private. Existing overloads are unchanged and still default to MD5

# [9.13.1]
- SMS: Fixed `trusted_recipient` being serialized nested inside the `sms` settings object instead of at the top level of the message body, so `SmsTextRequest.builder().trustedRecipient(...)` now matches the Messages API contract (MMS and RCS were already correct). Removed the incorrectly placed `trusted_recipient` accessor from `OutboundSettings`; use `SmsTextRequest.getTrustedRecipient()` instead

# [9.13.0]
- Messages: Added WhatsApp business-scoped user ID (BSUID) support
  - Outbound WhatsApp messages can now be sent to a BSUID (or parent BSUID) in the `to` field, in addition to a phone number. The recipient is accepted as-is (phone numbers are normalised) and not validated against a client-side format, so values accepted by the API are never rejected by the SDK
  - Added shared `WhatsappUser` model (`user_id`, `parent_user_id`, `wa_id`)
  - `InboundMessage`: added `whatsapp.sender` via `getWhatsappSender()`
  - `MessageStatus`: added `whatsapp.recipient` via `getWhatsappRecipient()` and WhatsApp `profile` via `getWhatsappProfile()`
  - WhatsApp `Profile`: added `getUsername()`

# [9.12.0]
- Conversations: Removed trailing slashes from Conversations API request URIs to prevent routing errors after the API gateway stopped normalising trailing-slash paths

# [9.11.0]
- SMS: Increased client reference (`client-ref`) maximum length from 40 to 100 characters, matching the Messages API

# [9.10.2]
- HTTP: Fixed stale pooled connection reuse by adding connection TTL, idle/expired eviction and inactivity validation to reduce intermittent `Connection reset` errors when reusing long-lived `VonageClient` instances

# [9.10.1]
- No changes, had to create to trigger a rebuild due to build system problem

# [9.10.0]
- Exceptions: Added `getRawRequest()` and `getRawResponse()` methods to `VonageApiResponseException` for debugging API errors
- Messages: RCS TTL is now publicly settable on all RCS message types, with validation between 300 and 2592000 seconds

# [9.9.0]
- Video: Added post-call transcription options
- Video: Added connections list calls
- Verify v2: Added support for `template_id` parameter

# [9.8.0] - 2025-01-29
- Added deprecation notice for Java 8/1.8 users. Version 9.x will be the final version to support Java 8.
- Accounts: Internally switched to supporting only Basic Authorization header authentication
- Conversion: Internally switched to supporting only Basic Authorization header authentication
- Identity Insights: Added new API, covers Formatting, SimSwap, Original and Current Carrier checks
- Messages: Added `trusted_recipient` to SMS, MMS, and RCS
- Messages: Added support for Typing Indicators in WhatsApp
- Messages: Added `pool_id` support
- Number Insights: Internally switched to supporting only Basic Authorization header authentication
- Verify v1: Internally switched to supporting only Basic Authorization header authentication
- Verify: Deprecates the `sandbox` parameter
- Voice: Websocket Connections can now include custom authorization headers
- Voice: Answer Webhook adds support for SIP User-To-User incoming headers
- Voice: Add support for `shaken` signing on calls
- Voice: Added support for `sip_code` on incoming event webhooks
- Voice: Added support for Transfer NCCO action
- Voice: Added support for Wait NCCO action

# [9.7.0] - 2025-12-04
- Added native RCS message types (card, carousel) and suggestions support to eliminate need for custom message type

# [9.6.0] - 2025-12-04
- MMS caption length increased on 3000
- Added new RCS param for messages to set the category
- Added additional whatsapp information for deserializing incoming messages that contain pricing.

# [9.5.0] - 2025-12-04
- Added `trusted-number` to SMS

# [9.4.2] - 2025-10-23
- Added missing supported languages (Lithuanian and Marathi) to `TextToSpeechLanguage` enum

# [9.4.1] - 2025-08-22
- Fixed typo for verify to correct the call to next workflow

# [9.4.0] - 2025-08-22
- Added `bidirectional` flag for websockets to support the new Bi-Directional Audio Connector

# [9.3.1] - 2025-05-08
- Fixed `CustomClient` return type validation (normalise to `Void` if unknown)
- Deprecated Verify v1, SIM Swap and Number Verification APIs

# [9.3.0] - 2025-05-07
- Added support for native failover in Messages API

# [9.2.0] - 2025-04-30
- Added support for setting additional request headers in `HttpConfig`
- Allow setting `HttpClient` and `HttpConfig` on `HttpWrapper`
- Bumped Jackson version to 2.19.0

# [9.1.0] - 2025-04-22
- Added custom HTTP requests support via `CustomClient` (see [README](README.md#custom-requests) for details)

# [9.0.0] - 2025-04-08
- Removed deprecations (classes, methods, constructors, packages etc.)
  - Removed Meetings, Proactive Connect and Number Insight v2 APIs
- Removed Pricing API (was contained in `com.vonage.client.account.*`)
- Refactored `RequestSigning` and `com.vonage.client.auth.hashutils.*` classes (mostly internal changes)
- Standardised handling of query parameters using `AbstractQueryParamsRequest` class
- Removed `public static fromJson(String)` methods from all non-webhook classes
- Moved most enums from inner classes to their own file / class
- Standardised enum parsing (see `Jsonable.fromString(String, Class<E>)`)
  - Removed `UNKNOWN` enums where it is not an actual value
  - Invalid enums now return `null` instead of throwing `IllegalArgumentException` to facilitate parsing response data
- Unified `Psd2Request.Workflow` and `VerifyRequest.Workflow` enums (moved to upper level)
- Removed WhatsApp Interactive (Codeless) workflow support in Verify v2 API
- Refactored Number Insight API to properly support Advanced insights
  - Removed `async` parameter from `AdvancedInsightRequest`
  - Added `AdvancedAsyncInsightRequest` and `AdvancedAsyncInsightResponse` classes
  - Made `callback` parameter mandatory in `AdvancedAsyncInsightRequest.Builder`
  - Added `InsightClient.getAdvancedAsyncNumberInsight(AdvancedInsightAsyncRequest)` method
- Refactored Application API capabilities to make adding webhooks more declarative and correct by construction
  - All capabilities now have explicit methods for specifying valid webhook types
  - `addWebhook` and `removeWebhook` methods have been removed - `null` parameters are now used to remove webhooks
- Added `Application.builder(String)` as an option for updating an application by ID from scratch
- Removed `StreamCompositionLayout.Builder` - replaced by three valid presets as static methods instead
- Added `Verify2Client#isValidVerificationCode(UUID, String)` method to simplify checking verification codes
- Renamed `com.vonage.client.voice.Endpoint` to `CallEndpoint`
- Renamed `com.vonage.client.voice.ncco.Endpoint` to `ConnectEndpoint`
- Refactored `CallInfoPage` to be aligned with other HAL responses (now extends `HalPageResponse`)
  - Now returns the embedded calls directly as a list rather than array
- Added `get` prefix to `VideoStream` and `HlsSettings` accessors
- `NumbersClient#listNumbers` now returns `List<OwnedNumber>` instead of `ListNumbersResponse`
- `NumbersClient#linkNumber` now assigns the number to the application by ID
- Use stronger data types in responses:
  - `Application` `id` now uses `UUID`
  - `OwnedNumber` `features` uses enum
  - `CallInfo` `rate` and `price` now use `Double`
  - `CallInfo` and `Call` use `Instant` for timestamps
  - `WebSocketEndpoint` `contentType` uses `WebSocket.ContentType` enum
  - `Call` `answerMethod` now uses `EventMethod` enum
  - `CallEndpoint` and `ConnectEndpoint` `type` now uses `EndpointType` enum
  - `ListUsersRequest.SortOrder` uses enum from `com.vonage.client.common.SortOrder`
  - `com.vonage.client.messages.MessageType` replaced by `com.vonage.client.common.MessageType` enum

# [8.20.1] - 2025-03-20
- Removed `brand` length limit in Verify v2 request

# [8.20.0] - 2025-03-19
- Added `quantizationParameter` to Video Archive
- Fixed custom event type parsing and creation in Conversation API
- Added support for the following event types in Conversation API:
  - `member:invited`
  - `member:joined`
  - `member:left`
  - `rtc:hangup`
  - `sip:hangup`

# [8.19.0] - 2025-03-12
- Added start / stop text-to-speech and audio stream endpoints to Conversation API
- Exposed `StreamPayload` in Voice API and added Builder
- Added builder and custom headers for `MemberChannel` in Conversation API
- Added support for the following event types in Conversation API:
  - `audio:dtmf`
  - `audio:record:done`
  - `audio:speaking:off`
  - `audio:speaking:on`
  - `member:media`
  - `rtc:answer`
  - `rtc:answered`
  - `rtc:ringing`
  - `rtc:status`
  - `rtc:transfer`
  - `sip:amd_machine`
  - `sip:answered`
  - `sip:machine`
  - `sip:ringing`

# [8.18.0] - 2025-03-05
- Added MMS Text, File and Content outbound message types
- Added `getFileName` and `getFileCaption` to `com.vonage.client.messages.InboundMessage`

# [8.17.0] - 2025-02-28
- Added user/domain name support to `com.vonage.client.voice.ncco.SipEndpoint`
- Improved Voice API documentation
- Deprecated primitive wrapper methods in NCCO action builders
- Deprecated singleton URL / Endpoint array/collection methods in Voice API
- Refactored `com.vonage.client.voice.CallsFilter` to extend `HalFilterRequest`
  - Deprecated `java.util.Date`-based methods
  - `getOrder()` returns a `com.vonage.client.common.SortOrder` instead of `CallOrder`
- Made constructors for response objects in Voice API package-private
- Basic auth header in Number Insight v1 requests instead of query parameters

# [8.16.2] - 2025-02-05
- Added `disconnected_by` enum to `com.vonage.client.voice.EventWebhook`
- Changed `AnswerWebhook#getUuid()` return type to String
- Updated Voice `Call` documentation

# [8.16.1] - 2025-02-04
- Removed mandatory `from` parameter for event creation in Conversation API
- Re-added URL domain validation in `VoiceClient.downloadRecordingRaw`
- Bumped JWT library version to 2.0.1
- Added `commons-codec` to runtime classpath to fix WS-2019-0379 warning

# [8.16.0] - 2025-01-31
- Added logging for requests & responses based on `java.util.logging`
- Improved SMS API documentation
- Deprecated Number Insight v2 / Fraud Score API
- Deprecated `real_time_data` in Number Insight API
- Minor internal refactoring based on code coverage improvements

# [8.15.1] - 2024-12-19
- Removed hardcoded domain validation from `VoiceClient.downloadRecordingRaw`

# [8.15.0] - 2024-12-03
- Added proxy support to `HttpConfig.Builder`
- Basic auth in header instead of query params in SMS API

# [8.14.0] - 2024-11-14
- Close HTTP responses to prevent resource leaks
- Added `RedactResponseException` and deprecated `VonageBadRequestException`
- Added `maxBitrate` to `com.vonage.client.video.Archive`
- Added varargs `removeCapabilities` method to `Application.Builder`

# [8.13.0] - 2024-10-28
- Added support for Verify custom templates

# [8.12.0] - 2024-10-21
- Added `network_apis` capability to Application API
- Added `mode` property to `InputAction` NCCO
- Refactored `InputAction.Builder` and added constructor validation
- Added `endpoint_type` to `AnswerWebhook`
- Added `@JsonCreator` annotation to webhook classes' `fromJson(String)` method
- Added `app_id` to `com.vonage.client.numbers.OwnedNumber`
- Fixed Viber Video message TTL field being set incorrectly
- Fixed incorrect serialisation of outbound WhatsApp Location message
- Added end-to-end encryption support for Video sessions
- Added `leg_persistence_time` to Application Voice capability
- Added `signed_callbacks` to Application RTC capability
- Added `name` field to `com.vonage.client.video.RenderResponse`

# [8.11.0] - 2024-09-25
- Added custom user agent property setting to `HttpConfig`
- Added RCS channel to Messages API
- Added `ackInboundMessage` and `revokeOutboundMessage` methods to `MessagesClient`
- Fixed `viber_service` deserialization in `com.vonage.client.messages.Channel`
- Added `thumbnail_url`, `video_url`, `image_url`, `ctwa_clid` and `media_type` to WhatsApp `Referral`
- Added `_self.href` property to `com.vonage.client.messages.InboundMessage`
- Added `reaction` and `button` types to WhatsApp messages
- Added `content` property to `InboundMessage` for MMS messages
- Removed `com.vonage.client.messages.internal.Text`
- Factored out common properties & validation for text, media and custom messages into `MessageRequest`
- Added interfaces for text and media `MessageRequest` builders

# [8.10.0] - 2024-08-02
- Added `targetApiKey` for buy & cancel number endpoints
- Added Builder for `UpdateNumberRequest` and deprecated setters
- Added `app_id` property to `UpdateNumberRequest` (replaces `messagesCallbackValue`)
- Added `applicationId` and `hasApplication` to `ListNumbersFilter`
- Builders for `ListNumbersFilter` and `SearchNumbersFilter`
- Improved / added missing documentation in Numbers API
- Deprecated setters in Numbers API
- `state` not included in Number Verification auth URL if null
- Deprecated Meetings API

# [8.9.4] - 2024-07-25
- Fixed UUID validation in `ConversationAction.Builder#canHear` and `canSpeak`
  - Changed signature of `canHear` and `canSpeak` methods to return Strings instead of UUIDs
- Validation for `endpoint`, `limit` and `timeOut` in `ConnectAction`
- Added Builder to `DtmfSettings` with validation

# [8.9.3] - 2024-07-23
- Made `com.vonage.client.conversations.GenericEvent` public
- Bumped `commons-codec` and `commons-lang3` versions

# [8.9.2] - 2024-07-12
- Refactoring to accommodate using v2.0.0 of Vonage JWT library
- Made `timestamp` optional in Conversion API
- Added response object to `Verify2Client.checkVerificationCode`
- Fixed `SpeechSettings.Language.NEPALI` (de)serialisation
- `fromRandomNumber` true if `from` is not specified in `Call.Builder`
- Fixed `com.vonage.client.voice.EventWebhook` deserialisation issue
  - `getCallUuid()` and `getRecordingUuid()` now return String instead of UUID

# [8.9.1] - 2024-07-09
- Fixed parsing issue in `ConversationsClient#listEvents`
- `body` method in `CustomEvent.Builder` is now accessible
- Bumped JWT library version to 1.1.3

# [8.9.0] - 2024-06-20
- Added `User-to-User` header in Voice Connect SIP endpoint
- Added missing custom `headers` field in `com.vonage.client.voice.SipEndpoint`
- Added Number Verification API
- Refactored Network auth
- Reduced Verify v2 minimum channel timeout

# [8.8.1] - 2024-05-30
- Fixes Maven POM metadata

# [8.8.0] - 2024-05-30
- Refactored auth
  - Split `TokenAuthMethod` into `ApiKeyQueryParamsAuthMethod` and `ApiKeyHeaderAuthMethod`
  - `AuthMethod#apply(RequestBuilder)` removed to decouple from Apache HttpClient
  - Refactored `RequestSigning`
    - Deprecated methods that use `NameValuePair` and modify the input collection
  - Improved testing of auth method application
  - Introduced intermediate interfaces
- Added Vonage Network Auth API (intended for internal use only)
- Added SIM Swap API
- Migrated to Maven from Gradle

# [8.7.0] - 2024-05-16
- Added missing supported languages to `TextToSpeechLanguage` enum
- Added `ttl` field to outbound MMS messages
- Added message reply context to Whatsapp outbound requests
- Added network code to `InboundMessage`

# [8.6.0] - 2024-04-18
- Added Experience Composer to Video API
- Fixed regression in `createSession` Video endpoint
- `muteSession` Video endpoint now returns `ProjectDetails`
- Added Verify capability to Application API

# [8.5.0] - 2024-04-12
- Added Live Captions and Audio Connector endpoints to Video API
- Added `publisheronly` role to Video API
- Added Verify v2 "Next Workflow" endpoint
- Updated validation logic for Verify v2 `brand` and SMS `from` parameters
- Removed `com.vonage.client.sms.HexUtil`
- Global configuration for Jackson in `Jsonable#createDefaultObjectMapper()`
  - Removed annotations on domain classes
  - Added `createJsonObjectMapper()` configuration override mechanism to `JsonableBaseObject`

# [8.4.0] - 2024-04-05
- Added Conversation API implementation
- Type inference for User channels (`com.vonage.client.users.channels`)
  - Added `com.vonage.client.common.ChannelType` enum
  - Added `@JsonSubTypes` for improved deserialisation support
  - Added `type` field to `Channel`
    - Methods `setTypeField()` and `removeTypeField()` for automatically setting / unsetting based on the class
- New class `com.vonage.client.common.HalFilterRequest`
  - Added `com.vonage.client.common.SortOrder`
  - Used for grouping common "List*Request" fields
- Bumped Jackson version to 2.17.0
- Bumped JWT library version to 1.1.1

# [8.3.0] - 2024-02-12
- Made `from` parameter mandatory in Verify v2 WhatsApp workflows
- Added `com.vonage.client.sms.MessageEvent` for SMS webhooks
  - Deprecated SMS classes in `com.vonage.client.incoming` package

# [8.2.0] - 2024-01-29
- Added Number Insight v2 API implementation
- New webhook deserialisation POJOs for Voice: `AnswerWebhook` and `EventWebhook`
- `toString`, `equals` and `hashCode` implemented for all domain response objects
- Added `content_id` and `entity_id` parameters for Verify v2 SMS workflow
- Added Builder for Verify v2 SMS & Silent Auth workflow requests
- Updated Voice NCCOs:
  - Added `mute`, `canSpeak` and `canHear` to `ConversationAction`
  - Added support for call recording transcription
  - Added `randomFromNumber` and `ringbackTone` to `ConnectAction`
  - Improved `SpeechSettings`:
    - Added `sensitivity` and `saveAudio`
    - Builder for (setters and constructor are now deprecated)
    - `endOnSilence` is now a Double instead of Integer
    - Validation for parameter boundaries

# [8.1.0] - 2024-01-04
- Added various missing fields in Messages API:
  - `webhook_version` and `webhook_url` for all outbound messages
  - MMS vCard `caption` (outbound)
  - MMS image `caption` (inbound)
  - Whatsapp file `name` (outbound)
  - Whatsapp `context_status` and `referral` (inbound)
  - SMS `count_total` and `network_code` (inbound)
  - SMS `ttl`, `encoding_type`, `content_id` and `entity_id` (outbound)
  - Whatsapp conversation type and ID (status update)
- Added optional `from` parameter to Verify v2 SMS workflow
- Fixed `length` not being set in `VerifyClient.verify` overload method
- Fixed incorrect HTTP method for updating Video Broadcast layout
- Internal refactoring of Video API implementation

# [8.0.0] - 2023-11-30
- Added `redirect_url` parameter to `SilentAuthWorkflow`
- Bumped Jackson version to 2.16.0
- Use String instead of UUID in `VoiceClient` call modification methods
- Added public `verifyRequestSignature` method to `RequestSigning`
- Replaced custom `Locale` enum in Verify v2 with `java.util.Locale`

# [8.0.0-rc2] - 2023-11-07
- Removed packages:
  - `com.vonage.client.legacyutils`
  - `com.vonage.client.logging`
  - `com.vonage.client.sns`
- Removed all references to `snsBaseUri`
- All future releases from v8.0.0 onwards will be to `com.vonage:server-sdk` Maven coordinates

# [7.11.1] - 2023-11-07
- Deprecated SNS client, `legacyutils` and `LoggingUtils`
- Un-deprecated Redact client
- Published relocation information in artifact metadata

# [8.0.0-rc1] - 2023-11-02
- Includes Video API from `8.0.0-beta4`
- Removed deprecations:
  - Removed dependency on `jakarta.servlet` and all methods which use `HttpServletRequest`
    - Including `com.vonage.client.voice.servlet` and `com.vonage.client.sms.callback.AbstractMOServlet`
  - Removed dependency `jackson-dataformat-hal`
    - Refactored `ListSecretsResponse`
  - Various public classes, methods & constructors have been removed from public view
    - `ip_address` in `AdvancedInsightRequest` and `CheckRequest`
    - `LineType` in `VerifyRequest`
    - `Call` public no-args constructor
    - Setter methods in Voice API
    - `ModifyCallResponse` and `Recording` classes
    - `modifyCall` method in `VoiceClient`
  - `LogoUploadsUrlResponse` uses String instead of `javax.activation.MimeType`

# [7.11.0] - 2023-10-31
- Added `verifySignature` utility method to Voice and Messages clients
- Added `applicationId(UUID)` overload to `VonageClient.Builder`
- Added direct call modification methods to `VoiceClient`
- Added `downloadRecordingRaw` and `saveRecording` methods to `VoiceClient`
- Deprecated `ModifyCallResponse` and `VoiceClient.modifyCall`
- Deprecated `VoiceClient.downloadRecording` and `Recording` class
- Internal refactoring of Voice API implementation
- Bumped `com.vonage:jwt` version to 1.1.0

# [7.10.0] - 2023-10-20
- Added more locales for Verify v2 and Meetings APIs
- Added `check_url` to `VerificationResponse` to support synchronous Silent Authentication
- Removed previously deprecated internal classes & methods
- Internal refactoring of Proactive Connect and Meetings API implementations
- Bumped Jackson version to 2.15.3
- Migrated all remaining tests to JUnit 5 and removed dependency on `vintage-engine`

# [7.9.0] - 2023-09-28
- Added `get-full-pricing` implementation of Pricing API in `AccountClient`
- Added master API key default overloads for secret management in Account API
- Deprecated public internal request classes in Account API
- Internal refactoring of Verify v1 and Account API implementations
- Added `/v1` to Meetings API endpoint URL paths
- Migrated assertions and test dependencies to JUnit 5

# [7.8.0] - 2023-09-07
- Added capability to configure request timeouts (default is 60 seconds)
- Deprecated custom HTTP client implementation setting
- Internal refactoring of Numbers, Conversion and Number Insight API implementations

# [7.7.0] - 2023-08-10
- Added Users API implementation
- Major refactoring of how endpoints are implemented internally
  - SMS, SNS, Redact, Verify v2, Subaccounts, Messages, Application have been refactored
- Introduced `Jsonable` and `QueryParams` in addition to `DynamicEndpoint` to reduce boilerplate
- Added missing fields to Application, capabilities and webhooks
- Removed `PageList` (replaced by `HalPageResponse`)
- Improved documentation for Application API implementation
- Relaxed UUID validation in `VoiceClient`

# [7.6.0] - 2023-06-30
- Added Proactive Connect API implementation
- Added Meetings API implementation
- Updated Subaccounts name & secret validation logic

# [7.5.0] - 2023-06-14
- Added Subaccounts API implementation
- Added custom PIN functionality to Verify v1
- Fixed Silent Auth action URL webhook deserialization issue

# [7.4.0] - 2023-05-18
- Added Verify v2 API implementation
- Added Advanced Machine Detection to Voice API
- Fixed VbcEndpoint NCCO
- Removed dependency on `jakarta.xml.bind`
- Made `jakarta.servlet` an optional dependency
- Deprecated all methods and classes that use `javax.servlet.HttpServletRequest`

# [7.3.0] - 2023-04-14
- Viber video message now requires setting duration and file size
- Numbers API now uses Basic auth in header rather than query params
- Made `jakarta.servlet-api` a required dependency (replacing `javax.servlet` as compileOnly)
- Use `jakarta.xml.bind-api` instead of `javax.xml.bind`
- Added `premium` and `level` fields to Start Talk request
- Refactored `TalkPayload` to use Builder pattern
- Added `vbc` and `app` endpoint types for voice calls
- Fixed incorrect serialisation of `random_from_number`
- Added Builder for constructing `Call` request
- Added validation for UUIDs, URLs and request objects in `VoiceClient`
- Made internal request classes for Voice API package-private
- Deprecated public-facing usages of `CallModifer` & `ModifyCallPayload`
- Deprecated setters on classes in Voice API in favour of builders / constructors
- `com.vonage.client.voice.WebSocketEndpoint` now uses Map for headers

# [7.2.0] - 2023-03-08
- Updates to Messages v1:
  - Added `InboundMessage` webhook class
  - Fixed timestamp format deserialization for MessageStatus (now returns an Instant)
  - Added Viber file and video message types
  - Added Action button support to Viber image and text messages 
  - Added WhatsApp Sticker message type
  - Added WhatsApp Location custom message type
  - Added WhatsApp Product custom message types
  - `client_ref` character limit increased to 100
  - Expanded valid message types to accommodate webhooks (MMS text, WhatsApp order, reply & unsupported)
- Deprecated Pay NCCO action (removed in 8.x)
- Deprecated WAPPush SMS (removed in 8.x)
- Bumped dependency versions

## [8.0.0-beta4] - 2023-02-24
- Removed Payments over the Phone NCCO
- Added SIP functionality to video API
- Added Broadcast functionality to video API
- Refactored Archives for consistency with Broadcast
- Use UUID as return type for IDs where applicable

## [8.0.0-beta3] - 2023-01-11
- Removed `WAPPush` SMS message type
- Fixed token generation (added missing claim & role as string)
- Fixed incorrect responses for `muteSession` and `muteStream` (they don't return anything)
- Improved handling of 200 / 204 responses for video endpoints which don't return anything

## [8.0.0-beta2] - 2022-12-15
- Added token generation capability to `VideoClient`
- Added varargs for `SetStreamLayoutRequest`
- `listArchives` endpoint takes as input `ListArchivesRequest` using builder pattern
- Simplified `muteSession` and `muteStream` invocation

# [7.1.1] - 2022-11-16
- Bumped Jackson version to 2.14

## [8.0.0-beta1] - 2022-11-15
- Maven artifact moved to `com.vonage:server-sdk`
- Initial implementation of [Vonage Video API](https://developer.vonage.com/api/video), with following functionality:
  - Create sessions
  - Retrieve or update stream layouts in a session
  - Create, retrieve, delete archives
  - Add / remove streams from archive
  - Change archive layout
  - Mute streams or individual participants in a session
  - Disconnect participants from a session
  - Send signal to participants in a session

## [7.1.0] - 2022-08-25
- Fixed parsing `MessageResponseException` when entity body is empty
- Added toggle for using Messages API Sandbox to `MessagesClient`
- Deprecated `request_type` in `VerifyRequest`
- Deprecated `ip_address` in `CheckRequest`
- Fixed incorrect `Content-Type` header in `VerifyEndpoint` (issue #405) and `CheckEndpoint`
- Added `network` field to `VerifyResponse`
- Added `estimated_price_messages_sent` to `CheckResponse` and `VerifyDetails`
- Updated `VerifyStatus` enum values
- Added missing documentation and validation to requests and responses in Verify API

## [7.0.0] - 2022-08-11
- Removed SMS Search API
- Deprecated Redact client
- Use `vonage-jwt-jdk:1.0.2` library instead of `nexmo-jwt-jdk:1.0.1`
- Ensure `User-Agent` is set in request headers
- Allow alphanumeric characters for SMS and MMS sender fields in Messages API
- `WhatsappRequest` sender must now be an E164 number
- Fixed incorrect restrictions on `WhatsappTemplateRequest`
  - Policy is now optional
  - Default locale is now `en`
  - Locale is now an enum rather than String
  - `parameters` is now `List<String>`
- Removed dependency on `commons-io` and `commons-lang3`
- Ensured User-Agent is set in request headers
- Added Premium text-to-speech flag in `TalkAction` NCCO
- Removed support for legacy `voiceName` parameter
- Updated SMS error status codes
- Added support for voice payments using NCCO action
- Updated NCCO classes
  - Fixed Action deserialization (issue #373)
  - Permit Object values for `WebSocketEndpoint` headers
  - Removed varargs `headers` method in `WebSocketEndpoint.Builder`
  - Made Builder constructors package-private
  - Added `headers` field to `SipEndpoint`
  - Use `java.net.URI` instead of String for URI fields
- Updated Number Insight to be consistent with API specification
  - Deprecated IP Address
  - Added missing `InsightStatus` codes
  - Added documentation to Insight Response fields
  - Moved AdvancedInsight enums to separate files
  - Added `real_time_data` to AdvancedInsightResponse

## [6.5.0] - 2022-06-20
- Added Messages v1 API implementation
- Added `get-full-pricing` endpoint
- Added `Content-Type` and `Accept` headers in requests where applicable
- Substantial internal refactoring

## [6.4.2] - 2022-04-14
- Added `call_uuid` to webhook call event.
- Bumped dependency versions

## [6.4.0] - 2021-05-28
- Adding Random From Number Feature for the Voice API, if set to `true`, the `from` number will be randomly selected from the pool of numbers available to the application making the call.
- adjusting operator used to check json payloads
- Adding extra parsing for top level Roaming Status in Advanced Number Insights

## [6.3.0] - 2021-05-20
- Added parsing for JSON payloads when reading inbound SMS signatures

## [6.2.0] - 2021-03-11
- Adding ContentId and EntityId to message class for DLT
- Adding Detail enum and string for certain voice webhooks

## [6.1.0] - 2020-12-17
- Adding Language and Style to the Voice Talk Action and the Talk Request
- Marking VoiceName as Deprecated

## [6.0.0] - 2020-11-16
## Added
- ASR (Automatic Speech Recognition)

### Changed
- Refactored Application v2 requests to remove duplicated code
- Deprecated Product.MESSAGE from RedactRequest. Use Product.MESSAGES instead
- Deprecated InsightClient#getStandardNumberInsight(number, country, cnam). Use InsightClient#getStandardNumberInsight(StandardInsightRequest) instead
- Deprecated InsightClient.getAdvancedNumberInsight(number, country, ipAddress, cnam). Use InsightClient#getAdvancedNumberInsight(AdvancedInsightRequest) instead
- Deprecated InsightClient.getAdvancedNumberInsight(number, country, ipAddress). Use InsightClient#getAdvancedNumberInsight(AdvancedInsightRequest) instead
- Deprecated public constructors and setters in VerifyRequest use VerifyRequest.Builder instead
- Deprecated MD5Util use HashUtil instead
- Removed setters from BaseRequest. Set fields in the builders of Psd2Request or VerifyRequest instead.

## [5.6.0] - 2020-11-10
### Added
- NotifyEvent structure for Notify Actions
- SHA256 hashing option

### Changed
- Changed application requests to use basic auth in header for authentication

### Fixed
- Fixed error throw when trying to log No Content responses

## [5.5.0] - 2020-09-08
- Nexmo rebranded to Vonage
### Added
- Added support for PSD2 verification

## [5.4.0] - 2020-08-20
### Added
- Added AppEndpoint support for ConnectAction.
- Added the ability to log the API response in when logger is set to debug mode.
- Added ability to override base url for:
  - Modify Call
  - Send DTMF
  - Stop Talk

## [5.3.0] - 2020-07-27
### Added
- Added support for new voice names added to the Voice API for [Text to Speech](https://developer.nexmo.com/voice/voice-api/guides/text-to-speech)

### Fixed
- Improved error handling when there are apparent networking issues

## [5.2.1] - 2019-12-18
### Added
- Added new workflows in `VerifyRequest`

## [5.2.0] - 2019-10-18
### Added
- Added support for verification workflows inside of `VerifyRequest`.
- Added support for transfer to NCCO via `VoiceClient#transferCall`.

### Fixed
- `VerifyClient` had methods that were still claiming to throw an `IOException`. This has been removed as it is not
  possible for it to be thrown.

## [5.1.0] - 2019-08-18

### Added
- Added support for setting an application id as a messages callback value in updating a number.
- Added support for specifying a number type when searching for a number to purchase.

## [5.0.0] - 2019-08-01

### Added
- Added support for updating account settings (delivery receipt URL and inbound SMS URL)
- Added support for [Async Number Insights](https://developer.nexmo.com/api/number-insight#getNumberInsightAsync) by setting the property `async` and `callback` on the `AdvancedInsightRequest` object.
- Add `ringback` support to the `onAnswer` part of the `PhoneEndpoint`.

### Changed
- Changed from Auth0 to the [Nexmo JWT Library](https://github.com/nexmo/nexmo-jwt-jdk).
- Renamed the `com.nexmo.client.applications` package to `com.nexmo.client.application`
- `ApplicationClient` now supports the [Applications v2](https://developer.nexmo.com/api/application.v2) API. This change has resulted in some backwards incompatibility.
- `NexmoClientException` is now a `RuntimeException`. The various sub client methods will still declare that it is being thrown, but it is no longer a requirement to catch the exception. Additionally, the `IOException` that was being thrown in each method has been converted to a `NexmoResponseParseException` to more accurately reflect when it is thrown. This is also an unchecked exception and catching is no longer required.
- The `NexmoUnacceptableAuthException` will now add which parameters are missing instead of which internal auth methods.

## [4.4.0] - 2019-06-10

### Added
- Added new voice 'MATTHEW' to `VoiceName` enum.

## [4.3.1] - 2019-05-24

### Fixed
- Fix UTF-8 Encoding for endpoints using JSON bodies.

## [4.3.0] - 2019-04-25

### Added
- Added `NotifyAction` for use in `NCCO`.

### Fixed
- Added header (application/json) for Redact client.
- Fixed Application Update to send json body as it is what the API now expects.

## [4.2.1] - 2019-04-02

### Fixed
- Fixed the product name in Redact API for `messages`.

## [4.2.0] - 2019-03-20

### Added
- Missing builders for `StreamAction`, `AdvancedInsightRequest`, `StandardInsightRequest`, and `BasicInsightRequest`.

### Fixed
- `AbstractMethod` will force UTF-8 charset for requests using `StringEntity`.
- Tests will now run using static builder methods for each of the classes that use builders for construction.

## [4.1.0] - 2019-03-15

### Added
- Added static `builder` methods to `Action` classes to reduce some of the verbosity around using them. You can now do `TalkAction action = TalkAction.builder("Hello World!").build();` instead of just `TalkAction action = new TalkAction.Builder("Hello World).build();`.
- Added static `builder` methods to `NexmoClient` to reduce some of the verbosity around instantiating the client.
- Added `ncco` property to the `Call` object for use in the `VoiceClient.createCall` method. You can now send an `Ncco` directly to the API instead of defining an `answer_url`.
## [4.0.1] - 2018-11-21

### Added
- `channels` property to `RecordAction` as it was unintentionally removed during the version 4 release.

## [4.0.0] - 2018-11-16

### Added
- Added `Ncco` class to wrap `Collection<Action>` and handle the serialization of NCCO json through `toJson`.
- Added the following `Builder` classes:
  - `ConnectAction.Builder`
  - `ConversationAction.Builder`
  - `InputAction.Builder`
  - `RecordAction.Builder`
  - `StreamAction.Builder`
  - `TalkAction.Builder`
- Added `PhoneEndpoint` to `com.nexmo.voice.ncco` package for use with `ConnectAction`.
- Added `WebSocketEndpoint` to `com.nexmo.voice.ncco` package for use with `ConnectAction`.
- Added `SipEndpoint` to `com.nexmo.voice.ncco` package for use with `ConnectAction`.
- Added `EventMethod` enumeration to replace the usage of strings.
- Added `EventType` enumeration and the ability to specify the `eventType` property of `ConnectAction`.
- Added `NexmoClient.Builder` to allow for fluent creation of `NexmoClient`.
- Added `getBasicNumberInsight`, `getStandardNumberInsight`, and `getAdvancedNumberInsight` to `InsightClient` which takes a respective `*InsightRequest`.
- Added `CallerIdentity` data object to be used in number insight.
- Added `Builder` to `CallsFilter` class to make filtering search results more intuative.

### Changed
- Renamed all `Ncco` classes to `Action` classes:
  - Renamed `Ncco` interface to `Action`
  - Renamed `ConnectNcco` to `ConnectAction`
  - Renamed `ConversationNcco` to `ConversationAction`
  - Renamed `InputNcco` to `InputAction`
  - Renamed `RecordNcco` to `RecordAction`
  - Renamed `StreamNcco` to `StreamAction`
  - Renamed `TalkNcco` to `TalkAction`
- All `Action` classes now must be constructed through the provided `Builder` class.
- All `Action` classes are now immutable.
- The `eventUrl` property of `ConnectAction`, `ConversationAction`, `InputAction`, and `RecordAction` is now a `Collection<String>` instead of an array.
- The `eventMethod` property of `ConnectAction`, `ConversationAction`, `InputAction`, and `RecordAction` is now an `EventMethod` enum instead of a String.
- Removed `ConnectWebSocketNcco` as it is built into `ConnectAction`.
- `VerifyClient` will now return `*Response` instead of `*Result` objects.
- Refactored `com.nexmo.client.voice.endpoints` to be part of the `com.nexmo.client.voice` package.
- Made all `*Endpoint` and `*Method` classes package scoped. Users should always go through the appropriate `Client` classes.
- Moved `AbstractMethod` to the root package.
- Removed legacy `setUri` methods from the various `VoiceClient` endpoints. This should be done through `HttpConfig`.
- Changed `BasicInsightRequest`, `StandardInsightRequest`, and `AdvancedInsightRequest` to use builders as constructor
  telescoping is clunky. Added some static factory methods to these classes to allow shortcutting through the builder for "simple" requests.
- Updated `BasicInsightEndpoint`, `StandardInsightEndpoint`, and `AdvancedInsightEndpoint` to a more restrictive scope and moved them to the `com.nexmo.client.insight` package.
- Changed `status` property of `BasicInsightResponse` to an `InsightStatus` enumeration.
- Changed `SendMessageEndpoint` from XML to JSON. It now returns a `SmsSubmissionResponse` instead of an array result.

## [3.10.0] - 2018-11-02

### Added
- Added the ability to specify the number of channels to record in `RecordNcco`

### Changed
- Update base uri to always have the version string appended to it.

## [3.9.0] - 2018-10-18
### Added
- Added missing voices to `VoiceName` enum.
- Added configuration object to be used with `HttpWrapper` to allow for customization.
- Added the ability to customize the base URI used for the various endpoints.
- Added `ConnectWebSocketNcco` to handle connecting to WebSocket endpoints similar to `ConnectNcco` to maintain backwards compatibility.
- Added `getDisplayName` method to `VoiceName` to represent the name that is used in serialization.

### Changed
- `TalkNcco` to use `VoiceName` object instead of `String`
- `HttpWrapper` now uses system properties by default.

## [3.8.0] - 2018-09-19
### Added
- Added `com.nexmo.client.incoming.MessageEvent` to assist with the deserialization of the JSON payload used for incoming messages.
- Added `com.nexmo.client.incoming.CallEvent` to assist with the deserialization of the JSON payload used for call events.
- Added `com.nexmo.client.incoming.InputEvent` to assist with the deserialization of the JSON payload used for input events.
- Added `com.nexmo.client.incoming.RecordEvent` to assist with the deserialization of the JSON payload used for record events.
- Added secret management methods to `AccountClient` in the form of the following methods:
  - `listSecrets` for listing all secrets.
  - `getSecret` for getting information on a specific secret.
  - `revokeSecret` for revoking a secret.
  - `createSecret` for creating a new secret.

### Changed
- User Agent String now includes the Java version in addition to the client version.
- `enum` classes that are used to deserialize JSON have been updated to return an `UNKNOWN` value instead of throwing an `IllegalArgumentException` when the value cannot be deserialized. These `enum`s are:
  - `RecordingFormat`
  - `MachineDetection`
  - `ModifyCallAction`
  - `CallDirection`
  - `CallStatus`
  - `RoamingDetails.RoamingStatus`
  - `AdvancedInsightResponse.PortedStatus`
  - `AdvancedInsightResponse.Validity`
  - `AdvancedInsightResponse.Reachability`

### Fixed
- Updated `StreamNcco`'s `streamUrl` to serialize into an array for use in the Voice API.

## [3.7.0] - 2018-08-10
### Added
- Added `RedactClient` and the ability to interact with the Nexmo Redact API.

### Changed
- `TalkNcco` now uses `VoiceName` internally instead of `String` for the `voiceName` property.

## [3.6.0] - 2018-07-06
### Added
- Added `getSmsPrice` to `AccountClient` for getting SMS pricing for a country.
- Added `getVoicePrice` to `AccountClient` for getting voice pricing for a country.
- Added `getPrefixPrice` to `AccountClient` for getting SMS and voice pricing for a prefix.
- Added `topUp` to `AccountClient` for topping up your account which has auto-reload enabled.
- Added `getSms` to `SmsClient` for searching for a single message by id.
- Added `ConversionClient` and the ability to interact with the Nexmo Conversion API.

## [3.5.0] - 2018-05-29
### Changed
- Updated `VerifyClient` to use the JSON endpoints instead of XML.
- Updated endpoints which are used by `VerifyClient` from public to package scope in order to encourage usage through `VerifyClient`.
- Deprecated XML version of the following endpoints:
  - `VerifyEndpoint`
  - `CheckEndpoint`
  - `SearchEndpoint`

- Deprecated the following XML results:
  - `VerifyResult` should use `VerifyResponse`
  - `CheckResult` should use `CheckResponse`
  - `SearchResult` should use `SearchVerifyResponse`

- Deprecated the following XML methods:
  - `VerifyCheckMethod`

### Added
- Added `VerifyStatus` enumeration to use for statuses coming back from the verify endpoint.
- Added `VerifyResponse`, `CheckResponse`, and `SearchVerifyResponse` for JSON responses to match other JSON using endpoints.
- Added `VerifyMethod`, `CheckMethod`, and `SearchMethod` for better segregation between endpoint and method classes.
- Add `split` attribute to the `RecordNcco` object.

### Fixed
- Updated `ConversationNcco`'s `musicOnHoldUrl` to serialize into an array for use in the Voice API.

## [3.4.1] - 2018-05-11

### Changed
- Updated Jackson Databind dependency to newer version.

## [3.4.0] - 2018-05-08

### Changed
- Modify call now works with the API again, returning `null` (because the API now returns 204 No Content)
- VerifyRequest now supports all supported parameters.
- Client-side validation for the `from` parameter's length on the `Message` class has been removed.

### Added
- Add `level` attribute to the `TalkNcco` object.

## [3.2.0] - 2017-11-30

### Changed
- Add signature authentication support to the API endpoints which support it.

## [3.1.0] - 2017-10-24

### Added
- Add `NexmoClient.generateJwt`
- Add `VoiceClient.downloadRecording`

### Changed
- Made exceptions from `AuthCollection`'s `getAuth` and `getAcceptableAuthMethod` more specific. (Backwards compatible change)


## [3.0.0] - 2017-10-19

### Changed
- `ModifyCallPayload.action` is now a value of the enum `ModifyCallPayload.Action`.
- All calls now throw `HttpResponseException` if an abnormal HTTP status code is returned from the Nexmo API.

### Fixed
- Added missing values for CallStatus: FAILED, REJECTED, BUSY & CANCELLED

### Added
- Add missing setter for the Message.statusReportRequired property.
- Add `AccountClient.getBalance` method for getting an account balance.
- Add `NumbersClient.listNumbers` method.
- Add `NumbersClient.searchNumbers` method.
- Add `NumbersClient.cancelNumber` method.
- Add `NumbersClient.buyNumber` method.
- Add `NumbersClient.updateNumber` and `NumbersClient.linkNumber`.
- Add the ability to mute, unmute, earmuff, unearmuff and transfer an ongoing call.
- Add `VerifyClient.advanceVerification` and `VerifyClient.cancelVerification`
- Add `ApplicationClient` end methods for creating, updating, deleting, listing and getting configured applications.
- Add extra endpoints for searching SMS messages.

## [2.0.2] - 2017-05-04
### Fixed
- All URL-encoded PUT and POST requests are now UTF-8 instead of ISO-8859-1.
- The event url is properly set on a `Call`

### Added
- Number Insight now supports the `cnam` parameter for Standard and Advanced requests.

## [2.0.1] - 2017-03-18
### Changed
- Made servlet-api an optional dependency, so it isn't bundled in WAR files. (This could result in class conflicts in Tomcat.)

## [2.0.0] - 2017-03-16
### Added
- Nexmo Voice API
- Automated testing and code quality with Travis CI, Codecov and Codacy
- Publishing to Maven Central
- Complete refactoring and reorganisation of the library. All classes are now
  under the `com.nexmo.client` package.

### Changed
- New Insight API using non-deprecated endpoints.
- Migrate to Gradle
- Internal refactoring for unit testing
- Removed example code. See [nexmo-community/nexmo-java-quickstart](https://github.com/nexmo-community/nexmo-java-quickstart) instead.

## [1.5] - 2014-08-28
### Added
- Support for USSD submission

### Changed
- Include LICENSE.txt file and license in all source files
- Updated signature generation/verification in line with updates to Nexmo Service
- Include the 'network' field in the SmsSubmissionResult object

## [1.4] - 2012-10-30
### Changed
- Migrate to apache httpclient 4.1
- Switch from use of username/password to 'api_key' / 'api_secret'

## [1.3] - 2012-04-17
### Added
- Add support for 'signed' requests (using `NexmoSmsClientSignedRequests`)
- Message submissions can now specify a protocol-id value where required
- Add support for supplying a ValidityPeriod along with a Message when submitting a snsRequest
- Add support for performing reachability checks if the feature is enabled on your account
- Message submissions can now specify a message-class using the enum `com.nexmo.messaging.sdk.messages.parameters.MessageClass`
- Add support for supplying a network code to override the Nexmo automatic network detection (Feature must be enabled on your account)
- Adding constants for all current response codes
- Adding 'destination' and 'reachability' values to response object

### Changed
- Correcting some comments and log statements
- Fix some small things reported by findbugs
- Re-factor NexmoSmsClient. There are now subclasses of this client class depending on the level of security required
  -    `com.nexmo.messaging.sdk.NexmoSmsClient`: The default client
  -    `com.nexmo.messaging.sdk.NexmoSmsClientSSL`: Uses SSL / HTTPS to encrypt the requests
  -    `com.nexmo.messaging.sdk.NexmoSmsClientSignedRequests`: Signs the requests using the secret key assigned to your account
  -    `com.nexmo.messaging.sdk.NexmoSmsClientSignedRequestsSSL`: Signs the requests and uses SSL / HTTPS to encrypt

## [1.2] - 2011-07-18
### Added
- Add https support to message submissions
- Add 'ant example-https'  example task
- Add support for 'messagePrice' in the api response
- Add reporting of remaining-balance and message-price in the example scripts

## [1.1] 
### Added
- Add support for nexmo SNS service
- Ams submission - report comms-failure as an error response, not as an exception
- Ams submission - add support for 'remainingBalance' in the api response