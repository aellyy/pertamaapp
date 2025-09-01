package edu.uph.m23si2.pertamaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.uph.m23si2.pertamaapp.model.Mahasiswa;
import edu.uph.m23si2.pertamaapp.model.Matakuliah;
import edu.uph.m23si2.pertamaapp.model.Prodi;
import edu.uph.m23si2.pertamaapp.model.KHS;
import edu.uph.m23si2.pertamaapp.model.KHSDetail;

import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.RealmList;

public class LoginActivity extends AppCompatActivity {
    Button btnLogin;
    EditText edtNama, edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Realm.init(this);
        RealmConfiguration config = new RealmConfiguration.Builder()
                .name("default.realm")
                .schemaVersion(1)
                .allowWritesOnUiThread(true) // sementara aktifkan untuk demo
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(config);

        initData();
        btnLogin = findViewById(R.id.btnLogin);
        edtNama = findViewById(R.id.edtNama);
        edtPassword = findViewById(R.id.edtPassword);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toDashboard();
            }
        });
    }

    public void initData(){ // menambahkan data prodi, matakuliah, dan KHS (Realm)
        Realm realm = Realm.getDefaultInstance();
        // ==== kode yang sudah ada (Prodi & Matakuliah) ====
        realm.executeTransaction(r -> {
            Number maxId = r.where(Mahasiswa.class).max("studentID");
            Prodi prodiSI = r.createObject(Prodi.class,0);
            prodiSI.setFakultas("Fakultas Teknologi Informasi");
            prodiSI.setNama("Sistem Informasi");

            Matakuliah matMobile = r.createObject(Matakuliah.class,0);
            matMobile.setNama("Pemrograman Mobile Lanjut");
            matMobile.setSks(3);
            matMobile.setProdi(prodiSI);

            Matakuliah matPBO = r.createObject(Matakuliah.class,1);
            matPBO.setNama("Pemrograman Berorientasi Objek");
            matPBO.setSks(3);
            matPBO.setProdi(prodiSI);
        });

        realm.executeTransaction(r -> {
            String demoNim = "03081230021";

            if (r.where(KHS.class).equalTo("nim", demoNim).findFirst() == null) {
                KHS khs = r.createObject(KHS.class, demoNim);
                khs.setNama("Cindy");
                khs.setSemester("Semester 7");

                KHSDetail d1 = r.where(KHSDetail.class).equalTo("id", 0).findFirst();
                if (d1 == null) {
                    d1 = r.createObject(KHSDetail.class, 0L);
                    d1.setKodeMatkul("001");
                    d1.setNamaMatkul("Pemrograman Mobile Lanjut");
                    d1.setSks(3);
                    d1.setNilai("A");
                }

                KHSDetail d2 = r.where(KHSDetail.class).equalTo("id", 1).findFirst();
                if (d2 == null) {
                    d2 = r.createObject(KHSDetail.class, 1L);
                    d2.setKodeMatkul("002");
                    d2.setNamaMatkul("UI UX");
                    d2.setSks(3);
                    d2.setNilai("B");
                }

                RealmList<KHSDetail> list = new RealmList<>();
                list.add(d1);
                list.add(d2);
                khs.setDetails(list);
            }
        });

        Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show();
    }

    public void toProfil(){
        Intent intent = new Intent(this,ProfilActivity.class);
        intent.putExtra("nama",edtNama.getText().toString());
        startActivity(intent);
    }
    public void toDashboard(){
        Intent intent = new Intent(this,DashboardActivity.class);
        startActivity(intent);
    }
}