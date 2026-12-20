# AI-assisted review record — Lab 15

**AI assistant:** ChatGPT (GPT-6)  
**Date:** 2026-12-20  
**Review mode:** Ганцаарчилсан хувилбарын хүрээнд AI-assisted self-review  
**Checklist:** `review-checklist.md`-ийн зургаан чиглэл

## PR #1

[PR #1](https://github.com/WinniePooh1-bit/lab15/pull/1)-ийн diff-ийг correctness, API, test quality, error handling, style, coverage чиглэлээр шалгав.

| Олдвор | Шийдвэр |
|---|---|
| `1/3` зэрэг давтагдах бутархайн үр дүнг floating-point delta-тай шалгах тест дутуу. | Хүлээн зөвшөөрсөн. `divideRepeatingDecimal()` нэмсэн. |
| Хоёр сөрөг утгыг үржүүлэх тест дутуу. | Хүлээн зөвшөөрсөн. `multiplyTwoNegativeNumbers()` нэмсэн. |
| `int` үржвэрийн overflow behavior тодорхойлох шаардлагатай. | Няцаасан. Starter-ийн бусад arithmetic method ижил `int` semantics ашигладаг бөгөөд зааварт overflow exception шаардаагүй. |
| Тэг хуваагдагч `divide(0, 5)`-ийн тест дутуу. | Хүлээн зөвшөөрсөн. `divideZeroDividend()` нэмсэн. |

Эдгээр олдворын талаар PR-ийн inline thread дээр автор хариу бичсэн. Засварласан тестүүд PR #1-ийн эцсийн CI run #14 дээр 13 тестийн амжилтаар баталгаажсан.

## PR #2

[PR #2](https://github.com/WinniePooh1-bit/lab15/pull/2)-ийн review-ээр `percentOf` функцийн тестэд сөрөг утгын үр дүн дутуу байгааг тэмдэглэсэн. Автор хүлээн зөвшөөрч `percentOfNegativeValues()` нэмсэн. Энэ нэмэлт тест эцсийн PR #2 CI run #34 дээрх 16 амжилттай тестэд багтсан.

**Хязгаарлалт:** Энэ нь AI туслахтай хийсэн ганцаарчилсан review-ийн бүртгэл; хамтрагчийн review эсвэл approve хийгдсэн гэж тэмдэглээгүй.
