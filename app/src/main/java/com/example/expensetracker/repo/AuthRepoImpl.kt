package com.example.expensetracker.repo

import com.example.expensetracker.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.UserProfileChangeRequest

class AuthRepoImpl(private val auth: FirebaseAuth = FirebaseAuth.getInstance()) : AuthRepo {

    override fun currentUser(): UserModel? = auth.currentUser?.let {
        UserModel(it.uid, it.displayName.orEmpty(), it.email.orEmpty())
    }

    override fun register(name: String, email: String, password: String, done: (String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            val user = auth.currentUser
            if (!task.isSuccessful || user == null) {
                done(task.exception?.localizedMessage ?: "Could not create the account.")
                return@addOnCompleteListener
            }
            val profile = UserProfileChangeRequest.Builder().setDisplayName(name).build()
            // The account exists even if saving the name fails
            user.updateProfile(profile).addOnCompleteListener { done(null) }
        }
    }

    override fun login(email: String, password: String, done: (String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
            done(if (it.isSuccessful) null else it.exception?.localizedMessage ?: "Login failed.")
        }
    }

    override fun resetPassword(email: String, done: (String?) -> Unit) {
        auth.sendPasswordResetEmail(email).addOnCompleteListener {
            done(if (it.isSuccessful) null else it.exception?.localizedMessage ?: "Could not send the email.")
        }
    }

    // Signs out if the saved account was deleted or disabled. Offline users stay signed in.
    override fun checkSession(done: () -> Unit) {
        val user = auth.currentUser ?: return done()
        user.reload().addOnCompleteListener {
            if (it.exception is FirebaseAuthInvalidUserException) auth.signOut()
            done()
        }
    }

    override fun logout() = auth.signOut()
}