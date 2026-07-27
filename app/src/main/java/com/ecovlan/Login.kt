package com.ecovlan

import android.annotation.SuppressLint
import android.content.ContentValues.TAG
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.ecovlan.ProviderType.*
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthCredential
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_login.*
import kotlinx.android.synthetic.main.activity_otorgar_puntos.*
import kotlinx.android.synthetic.main.activity_registro_correo.*
import kotlin.system.exitProcess

private const val CORREO_USUARIO = "correo"
private const val PROVEEDOR = "proveedor"
private const val CORREO_ENCARGADO = "correo"
val db = FirebaseFirestore.getInstance()

@Suppress("DEPRECATION")
class Login : AppCompatActivity() {

    private val GOOGLE_SING_IN = 100

    @SuppressLint("ResourceAsColor")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.window.setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        this.window.navigationBarColor = R.color.color_verde_medio

        setContentView(R.layout.activity_login)

        click_BotonIngresar()
        click_BotonRegistrarCorreo()
        click_BotonRegistrarGoogle()
        //tapTxtOlvideContrasenia()
        cambioTexto() //Se ejecuta posterior a un error, al cambiar el texto erróneo, limpiándolo
        session()
    }

    override fun onStart() {
        super.onStart()
        loginLayout.visibility = View.VISIBLE
    }

    //Funcion que determina si un usuario inició sesión anteriormente (luego de cerrar la app),
    //en caso afirmativo, la mantiene abierta
    private fun session(){
        val prefs: SharedPreferences = getSharedPreferences(getString(R.string.prefs_file),
            MODE_PRIVATE
        )
        val email:String? = prefs.getString(CORREO_USUARIO,null)
        val provider:String? = prefs.getString(PROVEEDOR,null)
        if (email!=null && provider!=null){
            loginLayout.visibility = View.INVISIBLE
            showHome(email, valueOf(provider))
        }
        /*val prefs: SharedPreferences.Editor = getSharedPreferences(getString(R.string.prefs_file),
            Context.MODE_PRIVATE).edit()
        prefs.clear()
        prefs.apply()*/
    }

    private fun cambioTexto(){
        tieUsuario.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            }
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            }
            override fun afterTextChanged(p0: Editable?) {
                txtfUsuario.isErrorEnabled = false
            }
        })
        tieContraseña.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            }
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            }
            override fun afterTextChanged(p0: Editable?) {
                txtfContraseña.isErrorEnabled = false
            }
        })
    }

    /*fun tapTxtOlvideContrasenia(){
        txtOlvideMiContraseña.setOnClickListener {
            val principalEncIntent:Intent = Intent(this,PrincipalEnc::class.java)
            startActivity(principalEncIntent)
        }
    }*/

    fun click_BotonIngresar(){
        val btnIngresar = findViewById<Button>(R.id.btnIniciarSesion)
        btnIngresar.setOnClickListener {
            val tieUsuario:TextView = findViewById(R.id.tieUsuario)
            val tieContraseña:TextView = findViewById(R.id.tieContraseña)
            if (tieUsuario.text.isNotEmpty() && tieContraseña.text.isNotEmpty()){
                FirebaseAuth.getInstance().signInWithEmailAndPassword(tieUsuario.text.toString(),
                    tieContraseña.text.toString()).addOnCompleteListener {
                    if (it.isSuccessful){
                        showHome(it.result?.user?.email?:"", CORREO)
                    }else{
                        errorCampos()
                        //showAlert()
                    }
                }
            }else{
                errorCampos()
                //showAlert()
            }
        }
    }

    private fun errorCampos(){
        if (tieUsuario.text!!.isEmpty()){
            txtfUsuario.error = "Ingrese su correo electrónico"
        }else{
            txtfUsuario.isErrorEnabled = false
        }

        if (tieContraseña.text!!.isEmpty()){
            txtfContraseña.error = "Ingrese su contraseña"
        }else{
            txtfContraseña.isErrorEnabled = false
        }

        if (tieUsuario.text!!.isEmpty() && tieContraseña.text!!.isEmpty()){
            txtfUsuario.error = "Ingrese su correo electrónico"
            txtfContraseña.error = "Ingrese su contraseña"
        }else if(tieUsuario.text!!.isEmpty() && !tieContraseña.text!!.isEmpty()){
            txtfUsuario.error = "Ingrese su correo electrónico"
        }else if(!tieUsuario.text!!.isEmpty() && tieContraseña.text!!.isEmpty()){
            txtfContraseña.error = "Ingrese su contraseña"
        }else{
            txtfUsuario.error = "  "
            txtfContraseña.error = "Correo electrónico y/o contraseña inválidos"
        }
    }

    private fun click_BotonRegistrarCorreo(){
        val btnRegistroCorreo = findViewById<Button>(R.id.btnRegistroCorreo)
        btnRegistroCorreo.setOnClickListener(){
            val actRegistroCorreo: Intent = Intent(applicationContext, RegistroCorreo::class.java)
            startActivity(actRegistroCorreo)
        }
    }

    private fun click_BotonRegistrarGoogle(){
        btnRegistroGoogle.setOnClickListener(){
            val googleConf = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build()
            val googleClient = GoogleSignIn.getClient(this,googleConf)
            googleClient.signOut()
            startActivityForResult(googleClient.signInIntent,GOOGLE_SING_IN)
        }
    }

    private fun showAlert(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Error")
        builder.setMessage("Error de autenticación de usuario")
        builder.setPositiveButton("Aceptar",null)
        val dialog: AlertDialog = builder.create()
        dialog.show()
    }

    private fun showHome (email:String, provider:ProviderType){
        txtfUsuario.isErrorEnabled = false
        txtfContraseña.isErrorEnabled = false
        if (email == "roberto_martinez09@gmail.com" || esEmprendedor(email)){
            val homeEncargadoIntent:Intent = Intent(this,PrincipalEnc::class.java).apply {
                putExtra(CORREO_ENCARGADO, email)
                putExtra(PROVEEDOR,provider.name)
            }
            startActivity(homeEncargadoIntent)
        }else{
            val homeIntent:Intent = Intent(this,Principal::class.java).apply {
                putExtra("email",email)
                putExtra("provider",provider.name)
            }
            startActivity(homeIntent)
        }
        finish()
    }

    private fun esEmprendedor(email: String): Boolean {
        var esEmprendedor:Boolean = false
        esEmprendedor = (email == "eriiicarrillo@gmail.com" ||
                email == "lautaro.agustin2699@gmail.com" ||
                email == "luisvaldez@gmail.com" ||
                email == "mateo.fran@gmail.com" ||
                email == "soleemorenoo@gmail.com")
        return esEmprendedor
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == GOOGLE_SING_IN){
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)

            try {
                val account = task.getResult(ApiException::class.java)

                if (account != null){
                    val credential = GoogleAuthProvider.getCredential(account.idToken,null)
                    FirebaseAuth.getInstance().signInWithCredential(credential).addOnCompleteListener {
                        if (it.isSuccessful){
                            val usuario = it
                            /*val googleRegisterIntent:Intent = Intent(this,DePrueba::class.java).apply {
                                putExtra("email",usuario.result?.user?.email.toString())
                                putExtra("provider",GOOGLE)
                            }
                            startActivity(googleRegisterIntent)*/

                            db.collection("Reciclador").document(usuario.result?.user?.email.toString()).get()
                                .addOnCompleteListener { task ->
                                    val document = task.result
                                    if (document != null) {
                                        if (document.exists()){
                                            Log.d("TAG", "Document already exists.")
                                            showHome(account.email?:"",GOOGLE)
                                        } else {
                                            Log.d("TAG", "Document doesn't exist.")
                                            val googleRegisterIntent:Intent = Intent(this,DePrueba::class.java).apply {
                                                putExtra("email",usuario.result?.user?.email.toString())
                                                putExtra("provider",GOOGLE.name)
                                            }
                                            startActivity(googleRegisterIntent)
                                            finish()
                                        }

                                    } else {
                                        Log.d(TAG, "No such document")
                                    }
                                }
                                .addOnFailureListener { exception ->
                                    Log.d(TAG, "get failed with ", exception)
                                }


                        }else{
                            showAlert()
                        }
                    }
                }
            }catch (e: ApiException){
                //showAlert()
            }

        }
    }

}