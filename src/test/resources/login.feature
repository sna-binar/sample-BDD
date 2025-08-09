Feature: Login dan Logout
  Sebagai pengguna aplikasi
  Saya ingin dapat login dan logout dengan kredensial yang benar
  Sehingga saya bisa mengakses halaman secure dan keluar dengan aman

  Background:
    Given User berada di halaman login

  Scenario: Login berhasil dengan username dan password yang benar
    When User mengisi username dengan "tomsmith"
    And User mengisi password dengan "SuperSecretPassword!"
    And User menekan tombol login
    Then User diarahkan ke halaman "/secure"

  Scenario Outline: Login gagal dengan kredensial yang salah
    When User mengisi username dengan "<username>"
    And User mengisi password dengan "<password>"
    And User menekan tombol login
    Then User melihat pesan "<pesan_error>"

    Examples:
      | username      | password                | pesan_error                         |
      | user_salah    | SuperSecretPassword!    | Your username is invalid!           |
      | tomsmith      | password_salah          | Your password is invalid!           |

  Scenario: Logout setelah login berhasil
    Given User sudah login dan berada di halaman "/secure"
    When User menekan tombol logout
    Then User melihat pesan "You logged out of the secure area!"

