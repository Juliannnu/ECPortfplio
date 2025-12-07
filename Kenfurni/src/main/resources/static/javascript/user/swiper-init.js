/**----------------------------------------------------------------------------
 *
 *
 *
 *システム名　　：kenfurni
 *プログラム和名：KEN Interior Shop
 *プログラム名　：SwiperInitScript
 *概要　　　　　：Swiperカルーセルの初期化スクリプト。
 *　　　　　　　：ページ読み込み時にカルーセルをセットアップし、自動再生やナビゲーション、
 *　　　　　　　：レスポンシブ表示の設定を行う。
 *<変更履歴>
 *変更日　　　　：2025/06/26
 *変更者　　　　：瀬浪ゆりあ
 *変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */
document.addEventListener("DOMContentLoaded", function () {
  new Swiper(".mySwiper", {
    loop: true,
    autoplay: {
      delay: 4000,
      disableOnInteraction: false
    },
    pagination: {
      el: ".swiper-pagination",
      clickable: true
    },
    navigation: {
      nextEl: ".swiper-button-next",
      prevEl: ".swiper-button-prev"
    },
    slidesPerView: 3,
    spaceBetween: 24,
    breakpoints: {
      768: { slidesPerView: 3 },
      480: { slidesPerView: 2 },
      0:   { slidesPerView: 1 }
    }
  });
});