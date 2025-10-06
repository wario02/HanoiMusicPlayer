<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
xmlns:tools="http://schemas.android.com/tools"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="#121212"
tools:context=".MainActivity">

    <!-- Toolbar / Title -->
    <TextView
android:id="@+id/tvTitle"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Music Dashboard"
android:textSize="22sp"
android:textStyle="bold"
android:textColor="@android:color/white"
android:layout_centerHorizontal="true"
android:layout_marginTop="20dp" />

    <!-- Search Bar -->
    <LinearLayout
android:id="@+id/searchBar"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:background="#333333"
android:padding="8dp"
android:layout_below="@id/tvTitle"
android:layout_margin="16dp">

        <TextView
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Search:"
android:textColor="@android:color/white"
android:textSize="16sp"
android:layout_gravity="center_vertical" />

        <EditText
android:id="@+id/etSearch"
android:layout_width="0dp"
android:layout_height="wrap_content"
android:layout_weight="1"
android:hint="Enter song name"
android:padding="6dp"
android:background="@android:color/transparent"
android:textColor="@android:color/white"
android:hintTextColor="#AAAAAA"
android:inputType="text" />
    </LinearLayout>

    <!-- Dashboard Buttons -->
    <GridLayout
android:id="@+id/gridMenu"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:columnCount="2"
android:rowCount="2"
android:alignmentMode="alignMargins"
android:layout_below="@id/searchBar"
android:layout_marginTop="30dp"
android:padding="16dp">

        <!-- Playlists -->
        <Button
android:id="@+id/btnPlaylists"
android:layout_width="0dp"
android:layout_height="120dp"
android:layout_margin="10dp"
android:layout_columnWeight="1"
android:text="Playlists"
android:textSize="16sp"
android:background="#2196F3"
android:textColor="@android:color/white" />

        <!-- Downloads -->
        <Button
android:id="@+id/btnDownloads"
android:layout_width="0dp"
android:layout_height="120dp"
android:layout_margin="10dp"
android:layout_columnWeight="1"
android:text="Downloads"
android:textSize="16sp"
android:background="#4CAF50"
android:textColor="@android:color/white" />

        <!-- Online Songs -->
        <Button
android:id="@+id/btnOnline"
android:layout_width="0dp"
android:layout_height="120dp"
android:layout_margin="10dp"
android:layout_columnWeight="1"
android:text="Online Songs"
android:textSize="16sp"
android:background="#FF5722"
android:textColor="@android:color/white" />

        <!-- Settings -->
        <Button
android:id="@+id/btnSettings"
android:layout_width="0dp"
android:layout_height="120dp"
android:layout_margin="10dp"
android:layout_columnWeight="1"
android:text="Settings"
android:textSize="16sp"
android:background="#9C27B0"
android:textColor="@android:color/white" />
    </GridLayout>

    <!-- Bottom Player Controls -->
    <LinearLayout
android:id="@+id/playerControls"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:gravity="center"
android:layout_alignParentBottom="true"
android:background="#222222"
android:padding="12dp">

        <ImageButton
android:id="@+id/btnPrev"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:src="@android:drawable/ic_media_previous"
android:background="@android:color/transparent"
android:tint="@android:color/white" />

        <ImageButton
android:id="@+id/btnPlayPause"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:src="@android:drawable/ic_media_play"
android:background="@android:color/transparent"
android:tint="@android:color/white"
android:layout_marginHorizontal="20dp" />

        <ImageButton
android:id="@+id/btnNext"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:src="@android:drawable/ic_media_next"
android:background="@android:color/transparent"
android:tint="@android:color/white" />
    </LinearLayout>

</RelativeLayout>
