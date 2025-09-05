

# Mobile Technical Challenge - Crypto Tracker App

## Deskripsi
Aplikasi ini menampilkan daftar 50+ cryptocurrency teratas secara realtime. Aplikasi menggunakan **MVVM Architecture**, mengintegrasikan **REST API** untuk Toplist dan **WebSocket** untuk update harga realtime. Fitur-fitur utama meliputi:

- Menampilkan daftar cryptocurrency dengan nama, simbol, harga, dan perubahan 24 jam.
- Update harga secara realtime menggunakan WebSocket.
- Pull-to-refresh untuk mengambil data terbaru.
- Indikator loading (shimmer atau circular progress).
- Warna harga hijau/merah menandakan perubahan positif/negatif.
- Handling error jaringan.

## Teknologi & Library
- **Kotlin**  
- **Android Jetpack**: ViewModel, LiveData, RecyclerView  
- **OkHttp**: WebSocket connection  
- **Retrofit**: REST API request  
- **Gson**: JSON parsing  
- **Glide**: Menampilkan gambar (opsional jika ada logo coin)  
- **Material Design Components**: Toolbar, SwipeRefreshLayout



## Fitur Utama

-   **Realtime Update**: Harga coin berubah otomatis sesuai WebSocket update.
    
-   **Pull to Refresh**: Menarik layar ke bawah untuk refresh data Toplist.
    
-   **Warna Harga**: Hijau untuk naik, merah untuk turun.
    
-   **Error Handling**: Menampilkan error message jika jaringan gagal.


## Potensi Pengembangan (Jika Ada Waktu Lebih)

-   Menambahkan detail coin dengan chart harga historis.
    
-   Menambahkan filter / search coin.
    
-   Menambahkan notifikasi perubahan harga signifikan.
    
-   Optimasi performa scroll dan caching data offline.
