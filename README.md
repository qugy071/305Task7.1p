# SIT305 Task 7.1P - Lost and Found App

This is an Android Studio project developed for SIT305 Pass Task 7.1P. The app is a simple Lost and Found mobile application that allows users to create lost/found item adverts, view all adverts, filter adverts by category, attach an image, store a posting timestamp, and remove adverts after the owner is found.

## Project Overview

The goal of this app is to help connect lost items with their owners. Users can post details about a lost or found item, including contact information, category, location, date, description, and an image. All adverts are stored locally using SQLite.

This project focuses on a simple and functional student-level implementation rather than a production-level system.

## Features

- Create a new lost or found advert.
- Save advert details into a local SQLite database.
- Required form fields for name, phone, description, date, location, category, and image.
- Select an image for each advert using the Android system file picker.
- Automatically store a created date/time timestamp for each advert.
- View all lost and found adverts in a RecyclerView list.
- Display advert image thumbnails in the list.
- Filter adverts by category, such as Electronics, Pets, Wallets, Bags, Keys, Documents, Clothing, and Other.
- Tap an advert to view full details.
- Remove an advert after the owner has been found.

## Technologies Used

- Android Studio
- Java
- SQLite
- RecyclerView
- Material Components
- View Binding
- AndroidX libraries

## App Screens

The app contains the following main screens:

- Main screen: Provides two main actions, creating a new advert and viewing all items.
- Create advert screen: Allows users to enter advert details and choose an image.
- List screen: Displays all adverts and supports category filtering.
- Detail screen: Shows full advert information and includes a remove button.

## Project Structure

```text
app/
  src/main/
    java/com/example/lostfoundapp/
      data/
        Advert.java
        DatabaseHelper.java
      ui/
        MainActivity.java
        CreateAdvertActivity.java
        AdvertListActivity.java
        AdvertDetailActivity.java
        AdvertAdapter.java
        SimpleItemSelectedListener.java
    res/
      layout/
        activity_main.xml
        activity_create_advert.xml
        activity_advert_list.xml
        activity_advert_detail.xml
        item_advert.xml
      values/
        strings.xml
        colors.xml
        themes.xml
        arrays.xml
      drawable/
        bg_type_chip.xml
```
## SQLite Database Design

The app uses a local SQLite database named:

```text
lost_found.db
```

The main table is:

```text
adverts
```

The `adverts` table stores the following fields:

| Field | Type | Description |
|---|---|---|
| id | INTEGER | Primary key, auto-incremented advert ID |
| post_type | TEXT | Indicates whether the item is Lost or Found |
| name | TEXT | Name or title of the item/person posting |
| phone | TEXT | Contact phone number |
| description | TEXT | Description of the lost or found item |
| advert_date | TEXT | Date entered by the user for the lost/found item |
| location | TEXT | Location where the item was lost or found |
| category | TEXT | Item category, such as Electronics, Pets, Wallets, Bags, Keys, Documents, Clothing, or Other |
| image_uri | TEXT | Local URI of the selected image |
| created_at | TEXT | Date and time when the advert was created |

## How to Run the Project

1. Open Android Studio.
2. Select `Open`.
3. Open the project folder.

```text
Task7.1p
```

4. Wait for Gradle Sync to finish.
5. If Android Studio asks to install missing SDK components, accept the installation.
6. Select an emulator or connect an Android device.
7. Click the green `Run` button.

## Recommended Environment

- Android Studio
- JDK 17
- Android SDK API 35
- Minimum Android version: API 24

## How to Test

1. Run the app on an emulator or Android device.
2. On the main screen, tap `Create a new advert`.
3. Fill in all required fields:
   - Post type
   - Name
   - Phone
   - Description
   - Date
   - Location
   - Category
   - Image
4. Try saving without selecting an image to confirm that validation works.
5. Tap `Choose Image` and select an image from the emulator or device.
6. Tap `Save Advert`.
7. Return to the main screen and tap `Show all lost and found items`.
8. Confirm that the advert appears in the list with its details and image thumbnail.
9. Use the category filter to check that filtering works correctly.
10. Tap an advert to open the detail page.
11. Check that the full advert information is displayed.
12. Tap `Remove Advert`.
13. Return to the list and confirm that the advert has been deleted.

## Notes About Images in Emulator

If the emulator has no images available, add one before testing image upload.

Options:

- Drag a `.jpg` or `.png` image into the emulator window.
- Use Android Studio Device Explorer and upload an image to:

```text
/sdcard/Download/
```

- Use adb:

```bash
adb push ~/Desktop/test.jpg /sdcard/Download/
```

After adding an image, tap `Choose Image` in the app and select it from `Downloads` or `Images`.

## Assignment Requirement Coverage

This app satisfies the core Lost and Found App requirements:

- Uses SQLite for local storage.
- Allows users to create lost/found adverts.
- Requires image upload for each post.
- Stores a date/time stamp for each posting.
- Shows all lost and found items in a list.
- Supports category-based filtering.
- Allows users to remove adverts after the owner is found.

## Notes

This project is designed as a simple university assignment app. It does not use Firebase, cloud storage, login, or any backend service. All advert data is stored locally on the device using SQLite.
