package org.lab.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.jbosslog.JBossLog;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@ServerEndpoint("/ws/organizations")
@JBossLog
public class OrganizationWebSocket {
    private static final Set<Session> sessions = Collections.synchronizedSet(new HashSet<>());

    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session);
        log.info("WebSocket opened: " + session.getId());
    }

    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);
        log.info("WebSocket closed: " + session.getId());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        log.error("WebSocket error for session " + session.getId(), throwable);
        sessions.remove(session);
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        log.info("Received message from " + session.getId() + ": " + message);
    }

    public static void broadcastUpdate(String action, long organizationId) {
        String message = String.format("{\"action\":\"%s\",\"organizationId\":%d}", action, organizationId);
        synchronized (sessions) {
            for (Session session : sessions) {
                if (session.isOpen()) {
                    try {
                        session.getBasicRemote().sendText(message);
                    } catch (IOException e) {
                        log.error("Error sending message to session " + session.getId(), e);
                    }
                }
            }
        }
    }
}

