# Recipe API

Spring Boot kullanılarak geliştirilmiş bir tarif yönetim REST API'sidir. Tarif kayıtlarının oluşturulması, listelenmesi, güncellenmesi ve silinmesini sağlar.

Projede API ile veri modeli arasındaki veri transferi DTO yapısı ile ayrılmış, nesne dönüşümleri MapStruct kullanılarak gerçekleştirilmiştir.

## Özellikler

* Tüm tarifleri listeleme
* ID'ye göre tarif getirme
* Yeni tarif oluşturma
* Tarif bilgilerini güncelleme
* Tarif silme
* Request ve Response DTO kullanımı
* MapStruct ile DTO–Entity dönüşümü
* Veri doğrulama
* Merkezi exception yönetimi

## Kullanılan Teknolojiler

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* PostgreSQL
* Bean Validation
* MapStruct
* Lombok
* Maven

## Mimari

Proje katmanlı mimari kullanılarak geliştirilmiştir:

`Controller → Service → Repository → Database`

API veri akışında Entity nesneleri doğrudan istemciye açılmamaktadır:

`RecipeRequest → Recipe → RecipeResponse`

DTO ve Entity dönüşümleri `RecipeMapper` üzerinden MapStruct tarafından gerçekleştirilmektedir.

## API Endpointleri

| Method | Endpoint       | Açıklama                    |
| ------ | -------------- | --------------------------- |
| GET    | `/all`         | Tüm tarifleri listeler      |
| GET    | `/recipe/{id}` | ID'ye göre tarif getirir    |
| POST   | `/add`         | Yeni tarif oluşturur        |
| PUT    | `/update/{id}` | Tarif bilgilerini günceller |
| DELETE | `/delete/{id}` | Tarif kaydını siler         |

## Recipe Modeli

Tarif kayıtları aşağıdaki bilgileri içerir:

* `id`
* `name`
* `description`
* `ingredients`
* `prepTime`

## Validation

Tarif verileri üzerinde temel doğrulama kuralları uygulanmaktadır:

* Tarif adı boş bırakılamaz.
* Açıklama boş bırakılamaz ve en az 15 karakter olmalıdır.
* Malzemeler boş bırakılamaz.
* Hazırlama süresi 0'dan büyük olmalıdır.

## Exception Handling

Bulunamayan tarif kayıtları için özel `RecipeNotFoundException` kullanılmaktadır.

Exception yönetimi `GlobalExceptionHandler` üzerinden merkezi olarak gerçekleştirilmektedir.
