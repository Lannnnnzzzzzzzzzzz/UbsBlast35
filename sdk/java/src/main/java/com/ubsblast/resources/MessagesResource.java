package com.ubsblast.resources;

import static com.ubsblast.http.Http.encodeSegment;

import com.ubsblast.UbsBlastClient;
import com.ubsblast.http.BinaryResponse;
import com.ubsblast.http.HttpMethod;
import com.ubsblast.model.AlbumResponse;
import com.ubsblast.model.BatchCancelResponse;
import com.ubsblast.model.BatchStatusResponse;
import com.ubsblast.model.BulkMessageResponse;
import com.ubsblast.model.ChatHistoryMessage;
import com.ubsblast.model.DeleteMessageRequest;
import com.ubsblast.model.EditMessageRequest;
import com.ubsblast.model.ForwardMessageRequest;
import com.ubsblast.model.ListMessagesQuery;
import com.ubsblast.model.MessageHistoryQuery;
import com.ubsblast.model.MessageListResponse;
import com.ubsblast.model.MessageReceiptsResponse;
import com.ubsblast.model.MessageResponse;
import com.ubsblast.model.PinMessageRequest;
import com.ubsblast.model.ReactMessageRequest;
import com.ubsblast.model.ReactionRecord;
import com.ubsblast.model.ReplyMessageRequest;
import com.ubsblast.model.ClickButtonRequest;
import com.ubsblast.model.SendAlbumRequest;
import com.ubsblast.model.SendBulkRequest;
import com.ubsblast.model.SendContactRequest;
import com.ubsblast.model.SendLocationRequest;
import com.ubsblast.model.SendMediaRequest;
import com.ubsblast.model.SendAudioRequest;
import com.ubsblast.model.SendPollRequest;
import com.ubsblast.model.SendTemplateRequest;
import com.ubsblast.model.SendTextRequest;
import com.ubsblast.model.StarMessageRequest;
import com.ubsblast.model.VotePollRequest;
import com.ubsblast.model.SuccessResult;
import com.ubsblast.model.UnpinMessageRequest;
import java.util.List;

/**
 * Messages resource — sending and querying messages.
 *
 * <p>The real routes use the {@code /send-} prefix, e.g. {@code /messages/send-text}.
 */
public final class MessagesResource {
    private final UbsBlastClient client;

    public MessagesResource(UbsBlastClient client) {
        this.client = client;
    }

    /** List messages, optionally filtered by chat or sender. Returns a {@code { messages, total }} page. */
    public MessageListResponse list(String sessionId, ListMessagesQuery query) {
        return client.request(
            HttpMethod.GET,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages",
            query,
            null,
            MessageListResponse.class);
    }

    /** Send a text message. */
    public MessageResponse sendText(String sessionId, SendTextRequest body) {
        return sendText(sessionId, body, null);
    }

    public MessageResponse sendText(String sessionId, SendTextRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-text",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** Send an image (url or base64). */
    public MessageResponse sendImage(String sessionId, SendMediaRequest body) {
        return sendImage(sessionId, body, null);
    }

    public MessageResponse sendImage(String sessionId, SendMediaRequest body, String idempotencyKey) {
        return sendMedia(sessionId, "send-image", body, idempotencyKey);
    }

    /**
     * Send 2 to 30 photos as one album. Baileys only (whatsapp-web.js answers 501). On a 409 with code
     * {@code ALBUM_PARTIALLY_SENT} the error's body lists the photos that went out: check the chat rather than
     * sending the whole album again. An album takes as long as all its uploads, which can pass the default 30 s
     * timeout: raise it for a long album, and pass an idempotency key so a retry cannot send it twice.
     */
    public AlbumResponse sendAlbum(String sessionId, SendAlbumRequest body) {
        return sendAlbum(sessionId, body, null);
    }

    public AlbumResponse sendAlbum(String sessionId, SendAlbumRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-album",
            null,
            body,
            AlbumResponse.class,
            idempotencyKey);
    }

    /** Send a video (url or base64). */
    public MessageResponse sendVideo(String sessionId, SendMediaRequest body) {
        return sendVideo(sessionId, body, null);
    }

    public MessageResponse sendVideo(String sessionId, SendMediaRequest body, String idempotencyKey) {
        return sendMedia(sessionId, "send-video", body, idempotencyKey);
    }

    /** Send an audio file (url or base64). */
    public MessageResponse sendAudio(String sessionId, SendAudioRequest body) {
        return sendAudio(sessionId, body, null);
    }

    public MessageResponse sendAudio(String sessionId, SendAudioRequest body, String idempotencyKey) {
        return sendMedia(sessionId, "send-audio", body, idempotencyKey);
    }

    /**
     * Send a document (url or base64). {@code filename} is optional and is the name the recipient
     * sees; without it the gateway uses {@code "file"}, or the URL basename for a URL send on
     * whatsapp-web.js.
     */
    public MessageResponse sendDocument(String sessionId, SendMediaRequest body) {
        return sendDocument(sessionId, body, null);
    }

    public MessageResponse sendDocument(String sessionId, SendMediaRequest body, String idempotencyKey) {
        return sendMedia(sessionId, "send-document", body, idempotencyKey);
    }

    /** Send a sticker (url or base64). */
    public MessageResponse sendSticker(String sessionId, SendMediaRequest body) {
        return sendSticker(sessionId, body, null);
    }

    public MessageResponse sendSticker(String sessionId, SendMediaRequest body, String idempotencyKey) {
        return sendMedia(sessionId, "send-sticker", body, idempotencyKey);
    }

    /** Send a location. */
    public MessageResponse sendLocation(String sessionId, SendLocationRequest body) {
        return sendLocation(sessionId, body, null);
    }

    public MessageResponse sendLocation(String sessionId, SendLocationRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-location",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** Send a contact card. */
    public MessageResponse sendContact(String sessionId, SendContactRequest body) {
        return sendContact(sessionId, body, null);
    }

    public MessageResponse sendContact(String sessionId, SendContactRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-contact",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** Render and send a stored message template. */
    public MessageResponse sendTemplate(String sessionId, SendTemplateRequest body) {
        return sendTemplate(sessionId, body, null);
    }

    public MessageResponse sendTemplate(String sessionId, SendTemplateRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-template",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** Send a native WhatsApp poll (2–12 options). */
    public MessageResponse sendPoll(String sessionId, SendPollRequest body) {
        return sendPoll(sessionId, body, null);
    }

    public MessageResponse sendPoll(String sessionId, SendPollRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-poll",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** Reply to a specific message. */
    public MessageResponse reply(String sessionId, ReplyMessageRequest body) {
        return reply(sessionId, body, null);
    }

    public MessageResponse reply(String sessionId, ReplyMessageRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/reply",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /**
     * Click a button on a WhatsApp Business prompt. Baileys only: whatsapp-web.js returns 501.
     * Sends a structured reply proto quoted to the prompt, not a native UI tap.
     */
    public MessageResponse clickButton(String sessionId, ClickButtonRequest body) {
        return clickButton(sessionId, body, null);
    }

    public MessageResponse clickButton(String sessionId, ClickButtonRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/click-button",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** Forward a message to another chat. */
    public MessageResponse forward(String sessionId, ForwardMessageRequest body) {
        return forward(sessionId, body, null);
    }

    public MessageResponse forward(String sessionId, ForwardMessageRequest body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/forward",
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }

    /** React to a message (an empty {@code emoji} removes the reaction). */
    public SuccessResult react(String sessionId, ReactMessageRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/react",
            null,
            body,
            SuccessResult.class);
    }

    /**
     * Pin a message in its chat. durationSeconds must be 86400 (24h), 604800 (7d) or 2592000 (30d);
     * omit it for the server default of 24h. In a group only admins may pin.
     */
    public SuccessResult pin(String sessionId, PinMessageRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/pin",
            null,
            body,
            SuccessResult.class);
    }

    /** Cast a vote on a poll. Not supported on the Baileys engine (501). */
    public SuccessResult votePoll(String sessionId, VotePollRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/vote-poll",
            null,
            body,
            SuccessResult.class);
    }

    /**
     * Star or unstar a message. Best-effort on whatsapp-web.js, which silently ignores a message it
     * will not star.
     */
    public SuccessResult star(String sessionId, StarMessageRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/star",
            null,
            body,
            SuccessResult.class);
    }

    /** Remove a message's pin. */
    public SuccessResult unpin(String sessionId, UnpinMessageRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/unpin",
            null,
            body,
            SuccessResult.class);
    }

    /** Edit the text of a message sent by this account. 404 when the message is not found. */
    public MessageResponse editMessage(String sessionId, EditMessageRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/edit",
            null,
            body,
            MessageResponse.class);
    }

    /** Delete a message. */
    public SuccessResult delete(String sessionId, DeleteMessageRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/delete",
            null,
            body,
            SuccessResult.class);
    }

    /**
     * Get the message history for a chat (read live from WhatsApp). whatsapp-web.js only; Baileys
     * answers {@code 501}.
     */
    public List<ChatHistoryMessage> history(String sessionId, String chatId, MessageHistoryQuery query) {
        return client.requestList(
            HttpMethod.GET,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/" + encodeSegment(chatId) + "/history",
            query,
            null,
            ChatHistoryMessage.class);
    }

    /**
     * Fetch a message's stored media bytes: the archived file when one exists, else the inline
     * copy on the message row (covers media sent by this account); 404 when neither holds bytes.
     * The client timeout bounds the whole download.
     */
    public BinaryResponse media(String sessionId, String chatId, String messageId) {
        return client.requestBytes(
            HttpMethod.GET,
            "/api/sessions/"
                + encodeSegment(sessionId)
                + "/messages/"
                + encodeSegment(chatId)
                + "/"
                + encodeSegment(messageId)
                + "/media",
            null);
    }

    /** Get reactions for a specific message. whatsapp-web.js only; Baileys answers {@code 501}. */
    public List<ReactionRecord> reactions(String sessionId, String chatId, String messageId) {
        return client.requestList(
            HttpMethod.GET,
            "/api/sessions/"
                + encodeSegment(sessionId)
                + "/messages/"
                + encodeSegment(chatId)
                + "/"
                + encodeSegment(messageId)
                + "/reactions",
            null,
            null,
            ReactionRecord.class);
    }

    /**
     * Get who received, read and played a message the account sent. whatsapp-web.js only; Baileys
     * answers {@code 501}.
     */
    public MessageReceiptsResponse receipts(String sessionId, String chatId, String messageId) {
        return client.request(
            HttpMethod.GET,
            "/api/sessions/"
                + encodeSegment(sessionId)
                + "/messages/"
                + encodeSegment(chatId)
                + "/"
                + encodeSegment(messageId)
                + "/receipts",
            null,
            null,
            MessageReceiptsResponse.class);
    }

    /**
     * Send a batch of messages asynchronously. Returns HTTP 202 with a batch id;
     * poll the status via {@link #batchStatus(String, String)}.
     */
    public BulkMessageResponse sendBulk(String sessionId, SendBulkRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-bulk",
            null,
            body,
            BulkMessageResponse.class);
    }

    /** Poll the status/progress of a bulk send batch. */
    public BatchStatusResponse batchStatus(String sessionId, String batchId) {
        return client.request(
            HttpMethod.GET,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/batch/" + encodeSegment(batchId),
            null,
            null,
            BatchStatusResponse.class);
    }

    /**
     * Cancel a running batch. Requires an OPERATOR-level key. The reply carries no per-item results;
     * call {@link #batchStatus} for those.
     */
    public BatchCancelResponse cancelBatch(String sessionId, String batchId) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/batch/" + encodeSegment(batchId) + "/cancel",
            null,
            null,
            BatchCancelResponse.class);
    }

    // ── Internal ───────────────────────────────────────────────────────

    /** POST {@code /messages/send-<kind>} for the five media send helpers. */
    private MessageResponse sendMedia(String sessionId, String kind, Object body) {
        return sendMedia(sessionId, kind, body, null);
    }

    private MessageResponse sendMedia(String sessionId, String kind, Object body, String idempotencyKey) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/" + kind,
            null,
            body,
            MessageResponse.class,
            idempotencyKey);
    }
}
