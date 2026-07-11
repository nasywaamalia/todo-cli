# Dokumentasi Testing
Pengujian pada project ini menggunakan:

- JUnit 5
- Mockito
- JaCoCo

## Test Case

| TC ID | Scenario | Test Data | Expected Result | Priority |
|-------|----------|-----------|-----------------|----------|
| TC-01 | Menambah task | Judul = "Belajar Mockito" | Task berhasil ditambahkan | High |
| TC-02 | Menampilkan task saat kosong | Tidak ada data | Muncul pesan "Belum ada task." | High |
| TC-03 | Menampilkan daftar task | Terdapat beberapa task | Semua task berhasil ditampilkan | High |
| TC-04 | Edit task | ID = 3 | Judul task berhasil diubah | High |
| TC-05 | Edit task dengan ID yang tidak ada | ID = 99 | Muncul pesan "Task tidak ditemukan." | Medium |
| TC-06 | Hapus task | ID = 3 | Task berhasil dihapus | High |
| TC-07 | Hapus task dengan ID yang tidak ada | ID = 99 | Muncul pesan "Task tidak ditemukan." | Medium |
| TC-08 | Tandai task selesai | ID = 3 | Status task berubah menjadi selesai | High |
| TC-09 | Tandai task selesai dengan ID yang tidak ada | ID = 99 | Muncul pesan "Task tidak ditemukan." | Medium |
| TC-10 | Mengambil daftar task | getTasks() | Data task berhasil diperoleh | Low |

## Unit Testing

Pengujian dilakukan pada class `TaskService`. Total terdapat 10 unit test yang menguji fitur utama serta beberapa kondisi ketika ID task tidak ditemukan.

## Mocking

Mockito digunakan untuk membuat mock pada `TaskRepository`, sehingga proses pengujian `TaskService` tidak bergantung pada implementasi repository yang sebenarnya.

Contoh:

```java
TaskRepository repository = mock(TaskRepository.class);
```

Data untuk pengujian dibuat menggunakan:

```java
when(repository.getAllTasks()).thenReturn(tasks);
```

Sedangkan untuk memastikan method dijalankan digunakan:

```java
verify(repository).updateTask(eq(0), any(Task.class));
```

## Hasil Pengujian

Semua unit test berhasil dijalankan
Tests run: 10
Failures: 0
Errors: 0
BUILD SUCCESS


## Code Coverage

Code coverage dibuat menggunakan JaCoCo.
Berdasarkan hasil JaCoCo:
-Instruksi Coverage : 42%
- Branch Coverage : 55%
Laporan coverage dapat dilihat pada:
target/site/jacoco/index.html
