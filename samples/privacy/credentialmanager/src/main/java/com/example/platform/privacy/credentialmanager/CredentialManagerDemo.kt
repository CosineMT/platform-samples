/*
 * Copyright 2025 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.platform.privacy.credentialmanager

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Scaffold demo screen for Credential Manager + Passkeys.
 *
 * This stub focuses on UI and flow wiring. The actual Credential Manager integration will
 * be added later with androidx.credentials dependencies and a small mock backend for challenges.
 */
@Composable
fun CredentialManagerDemoScreen() {
    val status = remember { mutableStateOf("Ready") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Credential Manager • Passkeys",
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = "Demonstrates unified credential flows: sign-in with a passkey, create a passkey, or fall back to password.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            // TODO: Implement GetCredentialRequest with GetPublicKeyCredentialOption (assertion)
            status.value = "Sign-in requested (passkey)."
        }) {
            Text("Sign in with passkey")
        }

        Button(onClick = {
            // TODO: Implement CreateCredentialRequest with CreatePublicKeyCredentialRequest (registration)
            status.value = "Create-passkey requested."
        }) {
            Text("Create a passkey")
        }

        OutlinedButton(onClick = {
            // TODO: Implement password fallback flow (mock)
            status.value = "Fallback password flow."
        }) {
            Text("Use password")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Status: ${status.value}", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Coming next: wiring to Credential Manager APIs and a tiny mock service for WebAuthn challenges.",
            style = MaterialTheme.typography.labelMedium
        )
    }
}