Soal 1
Outputnya A C D E, "B" gak muncul. angka[3] itu gak ada karena index cuma sampai 2, jadi error ArrayIndexOutOfBoundsException. Programnya langsung loncat ke catch (cetak C), terus finally pasti jalan (cetak D), terus lanjut ke E. "B" kelewat karena errornya udah kejadian duluan.

Soal 2

- ArithmeticException, karena dibagi nol.
- NullPointerException, karena nama itu null tapi dipanggil .length().
- NumberFormatException, karena "sepuluh" itu huruf, gak bisa dijadiin angka.
- ArrayIndexOutOfBoundsException, karena array isinya cuma 2 tapi ngambil index 5.

Soal 3
Ada dua salahnya:

- Urutan catch kebalik. Exception itu bapaknya semua exception, jadi kalau ditaruh di atas, dia nangkep semuanya duluan dan InputMismatchException gak kepake (compile error). Benerinnya: yang spesifik di atas, yang umum di bawah.
- Input salah gak dibuang. Kalau ngetik "abc", datanya masih nyangkut di Scanner, jadi looping terus. Benerinnya: tambahin sc.nextLine() di dalam catch.

Soal 4

throw dipakai buat ngelempar error-nya, sedangkan throws Exception buat ngasih tau kalau method ini bisa ngelempar error. Di main, method dipanggil dalam try-catch dan hasilnya Error: Saldo tidak mencukupi, karena narik 100000 padahal saldo 50000.

Soal 5

Programnya minta a dan b, terus dibagi. Pakai while (true) biar ngulang terus sampai berhasil. Ada dua catch: InputMismatchException kalau input bukan angka, dan ArithmeticException kalau b = 0. finally selalu cetak "--- Proses pengecekan selesai ---" di tiap percobaan.