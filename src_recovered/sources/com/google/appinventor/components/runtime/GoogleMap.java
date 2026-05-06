package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.appybuilder.iab.v3.Constants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.UiSettings;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.TileProvider;
import com.google.android.gms.maps.model.UrlTileProvider;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.OnInitializeListener;
import com.google.appinventor.components.runtime.util.YailList;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import gnu.math.DFloNum;
import gnu.math.IntNum;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.WRITE_EXTERNAL_STORAGE, android.permission.ACCESS_NETWORK_STATE, android.permission.INTERNET, android.permission.ACCESS_COARSE_LOCATION, android.permission.ACCESS_FINE_LOCATION, com.google.android.providers.gsf.permission.READ_GSERVICES, android.permission.WRITE_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.VISUALIZATION, description = "Visible component that show information on Google map.", version = 1)
@UsesLibraries(libraries = "google-play-services.jar,gson-2.1.jar,android-support-v4.jar")
public class GoogleMap extends AndroidViewComponent implements OnResumeListener, OnInitializeListener, OnPauseListener, GoogleMap.OnMarkerClickListener, GoogleMap.OnInfoWindowClickListener, GoogleMap.OnMarkerDragListener, GoogleMap.OnMapClickListener, GoogleMap.OnMapLongClickListener, GoogleMap.OnCameraChangeListener, LocationListener, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, OnMapReadyCallback {
    private static final double DEFAULT_RADIUS = 1000000.0d;
    public static final double RADIUS_OF_EARTH_METERS = 6371009.0d;
    private static final String TAG = "GoogleMap";
    private final String MAP_FRAGMENT_TAG;
    private final Handler androidUIHandler;
    private HashMap<Object, Integer> circles;
    private boolean compassEnabled;
    private final Activity context;
    private boolean enableCameraChangeListener;
    private boolean enableMapClickListener;
    private boolean enableMapLongClickListener;
    private final Form form;
    private GoogleMap googleMap;
    private boolean isMapReady;
    private int mAlpha;
    private List<DraggableCircle> mCircles;
    private int mColorHue;
    private int mFillColor;
    private GoogleApiClient mGoogleApiClient;
    private com.google.android.gms.maps.GoogleMap mMap;
    private MapFragment mMapFragment;
    private int mMarkerColor;
    private boolean mMarkerDraggable;
    private int mStrokeColor;
    private float mStrokeWidth;
    private UiSettings mUiSettings;
    private int mapType;
    private HashMap<com.google.android.gms.maps.model.Marker, Integer> markers;
    private YailList markersList;
    private boolean myLocationEnabled;
    private HashMap<com.google.android.gms.maps.model.Polygon, Integer> polygons;
    private boolean rotateEnabled;
    private Bundle savedInstanceState;
    private boolean scrollEnabled;
    private android.widget.LinearLayout viewLayout;
    private boolean zoomControlEnabled;
    private boolean zoomGesturesEnabled;
    private static final AtomicInteger snextCircleId = new AtomicInteger(1);
    private static final AtomicInteger sNextGeneratedId = new AtomicInteger(1);
    private static final AtomicInteger snextMarkerId = new AtomicInteger(1);
    private static final LocationRequest REQUEST = LocationRequest.create().setInterval(5000).setFastestInterval(16).setPriority(100);

    public GoogleMap(ComponentContainer container) throws IOException {
        super(container);
        this.markers = new HashMap<>();
        this.mapType = 1;
        this.myLocationEnabled = false;
        this.compassEnabled = true;
        this.rotateEnabled = true;
        this.scrollEnabled = true;
        this.zoomControlEnabled = true;
        this.zoomGesturesEnabled = true;
        this.mMarkerColor = Component.COLOR_BLUE;
        this.mMarkerDraggable = false;
        this.enableMapClickListener = false;
        this.enableMapLongClickListener = false;
        this.enableCameraChangeListener = false;
        this.circles = new HashMap<>();
        this.mCircles = new ArrayList(1);
        this.polygons = new HashMap<>();
        this.mStrokeWidth = 2.0f;
        this.mStrokeColor = -16777216;
        this.mColorHue = 0;
        this.mAlpha = 20;
        this.mFillColor = Color.HSVToColor(this.mAlpha, new float[]{this.mColorHue, 1.0f, 1.0f});
        this.androidUIHandler = new Handler();
        this.isMapReady = false;
        Log.i(TAG, "In the constructor of GoogleMap");
        this.context = container.$context();
        this.form = container.$form();
        this.savedInstanceState = this.form.getOnCreateBundle();
        Log.i(TAG, "savedInstanceState in GM: " + this.savedInstanceState);
        this.mGoogleApiClient = new GoogleApiClient.Builder(this.context, this, this).addApi(LocationServices.API).addConnectionCallbacks(this).addOnConnectionFailedListener(this).build();
        this.viewLayout = new android.widget.LinearLayout(this.context);
        int viewId = generateViewId();
        this.viewLayout.setId(viewId);
        this.MAP_FRAGMENT_TAG = "map_" + System.currentTimeMillis();
        Log.i(TAG, "map_tag:" + this.MAP_FRAGMENT_TAG);
        checkGooglePlayServiceSDK();
        checkGoogleMapInstalled();
        this.mMapFragment = (MapFragment) this.form.getFragmentManager().findFragmentByTag(this.MAP_FRAGMENT_TAG);
        if (this.mMapFragment == null) {
            Log.i(TAG, "mMapFragment is null.");
            this.mMapFragment = MapFragment.newInstance();
            FragmentTransaction fragmentTransaction = this.form.getFragmentManager().beginTransaction();
            Log.i(TAG, "here before adding fragment");
            fragmentTransaction.replace(this.viewLayout.getId(), this.mMapFragment, this.MAP_FRAGMENT_TAG);
            fragmentTransaction.commit();
        }
        setUpMapIfNeeded();
        container.$add(this);
        Width(-2);
        Height(-2);
        this.form.registerForOnInitialize(this);
        this.form.registerForOnResume(this);
        this.form.registerForOnPause(this);
    }

    private static int generateViewId() {
        int result;
        int newValue;
        do {
            result = sNextGeneratedId.get();
            newValue = result + 1;
            if (newValue > 16777215) {
                newValue = 1;
            }
        } while (!sNextGeneratedId.compareAndSet(result, newValue));
        return result;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Width(int width) {
        if (width == -1) {
            width = -2;
        }
        super.Width(width);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Height(int height) {
        if (height == -1) {
            height = -2;
        }
        super.Height(height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpMapIfNeeded() {
        if (this.mMap == null) {
            this.isMapReady = false;
            Log.i(TAG, "setUpMapIfNeeded. mMap is null");
            this.mMapFragment.getMapAsync(this);
            return;
        }
        this.isMapReady = true;
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(com.google.android.gms.maps.GoogleMap googleMap) {
        Log.i(TAG, "Yes, we have a google map...");
        this.isMapReady = true;
        this.mMap = googleMap;
        setUpMap();
    }

    private void setUpLocationClientIfNeeded() {
        if (this.mGoogleApiClient == null) {
            this.mGoogleApiClient = new GoogleApiClient.Builder(this.context, this, this).addApi(LocationServices.API).addConnectionCallbacks(this).addOnConnectionFailedListener(this).build();
        }
    }

    private void setUpMap() {
        Log.i(TAG, "in setUpMap()");
        this.mMap.setOnMarkerClickListener(this);
        this.mMap.setOnInfoWindowClickListener(this);
        this.mMap.setOnMarkerDragListener(this);
        setupUiSettings();
        MapIsReady();
    }

    private void setupUiSettings() {
        if (this.mUiSettings == null && this.mMap != null) {
            this.mUiSettings = this.mMap.getUiSettings();
            this.mUiSettings.setCompassEnabled(this.compassEnabled);
            this.mUiSettings.setRotateGesturesEnabled(this.rotateEnabled);
            this.mUiSettings.setScrollGesturesEnabled(this.scrollEnabled);
            this.mUiSettings.setZoomControlsEnabled(this.zoomControlEnabled);
            this.mUiSettings.setZoomGesturesEnabled(this.zoomGesturesEnabled);
        }
    }

    @SimpleFunction(description = "Enables/disables the compass widget on the map's ui. Call this only after event \"MapIsReady\" is received")
    public void EnableCompass(boolean enable) {
        if (this.isMapReady) {
            if (this.mUiSettings == null) {
                setupUiSettings();
            }
            this.compassEnabled = enable;
            this.mUiSettings.setCompassEnabled(enable);
        }
    }

    @SimpleProperty(description = "Indicates whether the compass widget is currently enabled in the map ui")
    public boolean CompassEnabled() {
        return this.mUiSettings.isCompassEnabled();
    }

    @SimpleFunction(description = "Enables/disables the capability to rotate a map on the ui. Call this only after the event \"MapIsReady\" is received.")
    public void EnableRotate(boolean enable) {
        if (this.isMapReady) {
            if (this.mUiSettings == null) {
                setupUiSettings();
            }
            this.rotateEnabled = enable;
            this.mUiSettings.setRotateGesturesEnabled(enable);
        }
    }

    @SimpleProperty(description = "Indicates whether the capability to rotate a map on the ui is currently enabled")
    public boolean RotateEnabled() {
        return this.mUiSettings.isRotateGesturesEnabled();
    }

    @SimpleFunction(description = "Enables/disables the capability to scroll a map on the ui. Call this only after the event \"MapIsReady\" is received")
    public void EnableScroll(boolean enable) {
        if (this.isMapReady) {
            if (this.mUiSettings == null) {
                setupUiSettings();
            }
            this.scrollEnabled = enable;
            this.mUiSettings.setScrollGesturesEnabled(enable);
        }
    }

    @SimpleProperty(description = "Indicates whether the capability to scroll a map on the ui is currently enabled")
    public boolean ScrollEnabled() {
        return this.mUiSettings.isScrollGesturesEnabled();
    }

    @SimpleFunction(description = "Enables/disables the zoom widget on the map's ui. Call this only after the event \"MapIsReady\" is received")
    public void EnableZoomControl(boolean enable) {
        if (this.mUiSettings == null) {
            setupUiSettings();
        }
        this.zoomControlEnabled = enable;
        this.mUiSettings.setZoomControlsEnabled(enable);
    }

    @SimpleProperty(description = "Indicates whether the zoom widget on the map ui is currently enabled")
    public boolean ZoomControlEnabled() {
        return this.mUiSettings.isZoomControlsEnabled();
    }

    @SimpleFunction(description = "Enables/disables zoom gesture on the map ui. Call this only after the event  \"MapIsReady\" is received. ")
    public void EnableZoomGesture(boolean enable) {
        if (this.isMapReady) {
            if (this.mUiSettings == null) {
                setupUiSettings();
            }
            this.zoomGesturesEnabled = enable;
            this.mUiSettings.setZoomGesturesEnabled(enable);
        }
    }

    @SimpleProperty(description = "Indicates whether the zoom gesture is currently enabled")
    public boolean ZoomGestureEnabled() {
        return this.mUiSettings.isZoomGesturesEnabled();
    }

    @SimpleEvent(description = "Indicates that the map has been rendered and ready for adding markers or changing other settings. Please add or updating markers within this event")
    public void MapIsReady() {
        Log.i(TAG, "Map is ready for adding markers and other setting");
        this.isMapReady = true;
        EventDispatcher.dispatchEvent(this, "MapIsReady", new Object[0]);
    }

    private void checkGooglePlayServiceSDK() {
        int googlePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(this.context);
        Log.i(TAG, "googlePlayServicesAvailable:" + googlePlayServicesAvailable);
        switch (googlePlayServicesAvailable) {
            case 1:
                this.form.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_NOT_INSTALLED, new Object[0]);
                break;
            case 2:
                this.form.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_SERVICE_UPDATE_REQUIRED, new Object[0]);
                break;
            case 3:
                this.form.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_DISABLED, new Object[0]);
                break;
            case 9:
                this.form.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_INVALID, new Object[0]);
                break;
        }
    }

    private void checkGoogleMapInstalled() {
        try {
            this.context.getPackageManager().getApplicationInfo("com.google.android.apps.maps", 0);
        } catch (PackageManager.NameNotFoundException e) {
            this.form.dispatchErrorOccurredEvent(this, "checkGoogleMapInstalled", ErrorMessages.ERROR_GOOGLE_MAP_NOT_INSTALLED, new Object[0]);
        }
    }

    @SimpleFunction(description = "Create a circle overlay on the map UI with specified latitude and longitude for center. \"hue\" (min 0, max 360) and \"alpha\" (min 0, max 255) are used to set color and transparency level of the circle, \"strokeWidth\" and \"strokeColor\" are for the perimeter of the circle. Returning a unique id of the circle for future reference to events raised by moving this circle. If the circle isset to be draggable, two default markers will appear on the map: one in the center of the circle, another on the perimeter.")
    public int AddCircle(double lat, double lng, double radius, int alpha, float hue, float strokeWidth, int strokeColor, boolean draggable) {
        int uid = generateCircleId();
        int fillColor = Color.HSVToColor(alpha, new float[]{hue, 1.0f, 1.0f});
        if (draggable) {
            DraggableCircle circle = new DraggableCircle(new LatLng(lat, lng), radius, strokeWidth, strokeColor, fillColor);
            this.mCircles.add(circle);
            this.circles.put(circle, Integer.valueOf(uid));
        } else {
            com.google.android.gms.maps.model.Circle plainCircle = this.mMap.addCircle(new CircleOptions().center(new LatLng(lat, lng)).radius(radius).strokeWidth(strokeWidth).strokeColor(strokeColor).fillColor(fillColor));
            this.circles.put(plainCircle, Integer.valueOf(uid));
        }
        return uid;
    }

    private Object getCircleIfExisted(int circleId) {
        Object circle = getKeyByValue(this.circles, Integer.valueOf(circleId));
        if (circle == null) {
            this.form.dispatchErrorOccurredEvent(this, "getCircleIfExisted", ErrorMessages.ERROR_GOOGLE_MAP_CIRCLE_NOT_EXIST, Integer.toString(circleId));
            return null;
        }
        return circle;
    }

    @SimpleFunction(description = "Remove a circle for the map. Returns true if successfully removed, false if the circle does not exist with the specified id")
    public boolean RemoveCircle(int circleId) {
        Object circle = getKeyByValue(this.circles, Integer.valueOf(circleId));
        if (circle == null) {
            return false;
        }
        if (circle instanceof DraggableCircle) {
            ((DraggableCircle) circle).removeFromMap();
            this.mCircles.remove(circle);
        }
        if (circle instanceof com.google.android.gms.maps.model.Circle) {
            ((com.google.android.gms.maps.model.Circle) circle).remove();
        }
        this.circles.remove(circle);
        return true;
    }

    @SimpleFunction(description = "Set the property of an existing circle. Properties include: \"alpha\"(number, value ranging from 0~255), \"color\" (nimber, hue value ranging 0~360), \"radius\"(number in meters)")
    public void UpdateCircle(int circleId, String propertyName, Object value) {
        Log.i(TAG, "inputs: " + circleId + "," + propertyName + ", " + value);
        float[] hsv = new float[3];
        Object circle = getCircleIfExisted(circleId);
        com.google.android.gms.maps.model.Circle updateCircle = null;
        if (circle != null) {
            if (circle instanceof DraggableCircle) {
                updateCircle = ((DraggableCircle) circle).getCircle();
            }
            if (circle instanceof com.google.android.gms.maps.model.Circle) {
                updateCircle = (com.google.android.gms.maps.model.Circle) circle;
            }
            try {
                Float val = Float.valueOf(Float.parseFloat(value.toString()));
                if (propertyName.equals("alpha")) {
                    int color = updateCircle.getFillColor();
                    Color.colorToHSV(color, hsv);
                    Integer alphaVal = Integer.valueOf(val.intValue());
                    int newColor = Color.HSVToColor(alphaVal.intValue(), hsv);
                    updateCircle.setFillColor(newColor);
                }
                if (propertyName.equals(PropertyTypeConstants.PROPERTY_TYPE_COLOR)) {
                    int alpha = Color.alpha(updateCircle.getFillColor());
                    int newColor2 = Color.HSVToColor(alpha, new float[]{val.floatValue(), 1.0f, 1.0f});
                    updateCircle.setFillColor(newColor2);
                }
                if (propertyName.equals("radius")) {
                    updateCircle.setRadius(val.floatValue());
                    if (circle instanceof DraggableCircle) {
                        com.google.android.gms.maps.model.Marker centerMarker = ((DraggableCircle) circle).getCenterMarker();
                        com.google.android.gms.maps.model.Marker oldMarker = ((DraggableCircle) circle).getRadiusMarker();
                        oldMarker.remove();
                        com.google.android.gms.maps.model.Marker newMarker = this.mMap.addMarker(new MarkerOptions().position(toRadiusLatLng(centerMarker.getPosition(), val.floatValue())).draggable(true).icon(BitmapDescriptorFactory.defaultMarker(210.0f)));
                        ((DraggableCircle) circle).setRadiusMarker(newMarker);
                        return;
                    }
                    return;
                }
                return;
            } catch (NumberFormatException e) {
                this.form.dispatchErrorOccurredEvent(this, "UpdateCircle", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, value.toString());
                return;
            }
        }
        this.form.dispatchErrorOccurredEvent(this, "UpdateCircle", ErrorMessages.ERROR_GOOGLE_MAP_CIRCLE_NOT_EXIST, Integer.valueOf(circleId));
    }

    @SimpleFunction(description = "Get all circles Ids. A short cut to get all the references for the eixisting circles")
    public YailList GetAllCircleIDs() {
        return YailList.makeList(this.circles.values());
    }

    @SimpleEvent(description = "Event been raised after the action of moving a draggable circle is finished. Possible a user drag the center of the circle or drag the radius marker of the circle")
    public void FinishedDraggingCircle(final int id, final double centerLat, final double centerLng, final double radius) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.1
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "a draggable circle:" + id + "finished been dragged");
                EventDispatcher.dispatchEvent(GoogleMap.this, "FinishedDraggingCircle", Integer.valueOf(id), Double.valueOf(centerLat), Double.valueOf(centerLng), Double.valueOf(radius));
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.viewLayout;
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        Log.i(TAG, "in onResume...Google Map redraw");
        if (this.myLocationEnabled) {
            setUpLocationClientIfNeeded();
            this.mGoogleApiClient.connect();
        }
        setUpMapIfNeeded();
    }

    @Override // com.google.appinventor.components.runtime.util.OnInitializeListener
    public void onInitialize() {
    }

    private void prepareFragmentView() {
        this.mMapFragment = MapFragment.newInstance();
        this.androidUIHandler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.2
            @Override // java.lang.Runnable
            public void run() {
                boolean dispatchEventNow = false;
                if (GoogleMap.this.mMapFragment != null) {
                    dispatchEventNow = true;
                }
                if (dispatchEventNow) {
                    FragmentTransaction fragmentTransaction = GoogleMap.this.form.getFragmentManager().beginTransaction();
                    fragmentTransaction.add(GoogleMap.this.viewLayout.getId(), GoogleMap.this.mMapFragment, GoogleMap.this.MAP_FRAGMENT_TAG);
                    fragmentTransaction.commit();
                    GoogleMap.this.setUpMapIfNeeded();
                    return;
                }
                GoogleMap.this.androidUIHandler.post(this);
            }
        });
    }

    @SimpleFunction(description = "Enable or disable my location widget control for Google Map. One can call GetMyLocation() to obtain the current location after enable this.\"")
    public void EnableMyLocation(boolean enabled) {
        Log.i(TAG, "@EnableMyLocation:" + enabled);
        if (this.myLocationEnabled != enabled) {
            this.myLocationEnabled = enabled;
        }
        if (this.mMap != null) {
            this.mMap.setMyLocationEnabled(enabled);
            if (enabled) {
                setUpLocationClientIfNeeded();
                this.mGoogleApiClient.connect();
            } else {
                this.mGoogleApiClient.disconnect();
            }
        }
    }

    @SimpleProperty(description = "Indicates whether my locaiton UI control is currently enabled for the Google map.")
    public boolean MyLocationEnabled() {
        return this.myLocationEnabled;
    }

    @SimpleFunction(description = "Get current location using Google Map Service. Return a YailList with first item beingthe latitude, the second item being the longitude, and last time being the accuracy of the reading.")
    public YailList GetMyLocation() {
        ArrayList<Object> latLng = new ArrayList<>();
        if (this.mGoogleApiClient != null && this.mGoogleApiClient.isConnected()) {
            Log.i(TAG, "client is connected");
            Location location = LocationServices.FusedLocationApi.getLastLocation(this.mGoogleApiClient);
            latLng.add(Double.valueOf(location.getLatitude()));
            latLng.add(Double.valueOf(location.getLongitude()));
            latLng.add(Float.valueOf(location.getAccuracy()));
        }
        return YailList.makeList((List) latLng);
    }

    @SimpleFunction(description = "Set the layer of Google map. Default layer is \"normal\", other choices including \"hybrid\",\"satellite\", and \"terrain\" ")
    public void SetMapType(String layerName) {
        if (layerName.equals("normal")) {
            this.mapType = 1;
        } else if (layerName.equals("hybrid")) {
            this.mapType = 4;
        } else if (layerName.equals("satellite")) {
            this.mapType = 2;
        } else if (layerName.equals("terrain")) {
            this.mapType = 3;
        } else {
            Log.i(TAG, "Error setting layer with name " + layerName);
            this.form.dispatchErrorOccurredEvent(this, "SetMapType", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, layerName + " is not the correct type");
        }
        if (this.mMap != null) {
            this.mMap.setMapType(this.mapType);
        }
    }

    @SimpleFunction(description = "Enable/Disable to listen to map's click event")
    public void EnableMapClickListener(boolean enabled) {
        Log.i(TAG, "@EnableMapClickListener:" + enabled);
        if (this.enableMapClickListener != enabled) {
            this.enableMapClickListener = enabled;
        }
        if (this.mMap != null) {
            Log.i(TAG, "enable map listener?: " + enabled);
            com.google.android.gms.maps.GoogleMap googleMap = this.mMap;
            if (!enabled) {
                this = null;
            }
            googleMap.setOnMapClickListener(this);
        }
    }

    @SimpleProperty(description = "Indicates if the mapClick event listener is currently enabled")
    public boolean MapClickListenerEnabled() {
        return this.enableMapClickListener;
    }

    @SimpleFunction(description = "Enable/disable to listen to map's long click event")
    public void EnableMapLongClickListener(boolean enabled) {
        Log.i(TAG, "@EnableMapLongClickListener:" + enabled);
        if (this.enableMapLongClickListener != enabled) {
            this.enableMapLongClickListener = enabled;
        }
        if (this.mMap != null) {
            Log.i(TAG, "enable long click listener?:" + enabled);
            com.google.android.gms.maps.GoogleMap googleMap = this.mMap;
            if (!enabled) {
                this = null;
            }
            googleMap.setOnMapLongClickListener(this);
        }
    }

    @SimpleProperty(description = "Indicates if the map longClick listener is currently enabled")
    public boolean MapLongClickListenerEnabled() {
        return this.enableMapLongClickListener;
    }

    @SimpleFunction(description = "Enable/Disable to listen to map's camera position changed event")
    public void EnableMapCameraPosChangeListener(boolean enabled) {
        Log.i(TAG, "@EnableMapCameraPosChangeListener:" + enabled);
        if (this.enableCameraChangeListener != enabled) {
            this.enableCameraChangeListener = enabled;
        }
        if (this.mMap != null) {
            Log.i(TAG, "enable cameraChangedListener?:" + enabled);
            com.google.android.gms.maps.GoogleMap googleMap = this.mMap;
            if (!enabled) {
                this = null;
            }
            googleMap.setOnCameraChangeListener(this);
        }
    }

    @SimpleProperty(description = "Indicates if the map camera's position changed listener is currently enabled")
    public boolean MapCameraChangedListenerEnabled() {
        return this.enableCameraChangeListener;
    }

    @SimpleProperty(description = "Indicates the current map type")
    public String MapType() {
        switch (this.mapType) {
            case 1:
                return "normal";
            case 2:
                return "satellite";
            case 3:
                return "terrain";
            case 4:
                return "hybrid";
            default:
                return null;
        }
    }

    @SimpleFunction(description = "Adding a list of YailLists for markers. The representation of a maker in the inner YailList is composed of: lat(double) [required], long(double) [required], Color, title(String), snippet(String), draggable(boolean). Return a list of unqiue ids for the added  markers. Note that the markers ids are not meant to persist after  the app is closed, but for temporary references to the markers within the program only. Return an empty list if any error happen in the input")
    public YailList AddMarkers(YailList markers) {
        float[] hsv = new float[3];
        ArrayList<Integer> markerIds = new ArrayList<>();
        Object[] array = markers.toArray();
        int length = array.length;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < length) {
                Object marker = array[i2];
                boolean addOne = true;
                if (marker instanceof YailList) {
                    Log.i(TAG, "interior YailLiat");
                    if (((YailList) marker).size() < 2) {
                        addOne = false;
                    }
                    Object latObj = ((YailList) marker).getObject(0);
                    Object lngObj = ((YailList) marker).getObject(1);
                    Log.i(TAG, "Type: " + latObj.getClass());
                    Log.i(TAG, "Type: " + lngObj.getClass());
                    Double lat = new Double(0.0d);
                    Double lng = new Double(0.0d);
                    if (!(latObj instanceof DFloNum) || !(lngObj instanceof DFloNum)) {
                        addOne = false;
                    } else {
                        lat = Double.valueOf(((DFloNum) latObj).doubleValue());
                        lng = Double.valueOf(((DFloNum) lngObj).doubleValue());
                    }
                    if (lat.doubleValue() < -90.0d || lat.doubleValue() > 90.0d || lng.doubleValue() < -180.0d || lng.doubleValue() > 180.0d) {
                        addOne = false;
                    }
                    int color = this.mMarkerColor;
                    String title = "";
                    String snippet = "";
                    boolean draggable = this.mMarkerDraggable;
                    if (((YailList) marker).size() >= 3) {
                        Log.i(TAG, "Type: " + ((YailList) marker).getObject(2).getClass());
                        Log.i(TAG, "Value: " + ((YailList) marker).getObject(2).toString());
                        Object colorObj = ((YailList) marker).getObject(2);
                        if (colorObj instanceof IntNum) {
                            color = ((IntNum) ((YailList) marker).getObject(2)).intValue();
                        } else {
                            addOne = false;
                        }
                    }
                    if (((YailList) marker).size() >= 4) {
                        Log.i(TAG, "Type: " + ((YailList) marker).getObject(3).getClass());
                        Log.i(TAG, "Value: " + ((YailList) marker).getObject(3).toString());
                        title = ((YailList) marker).getObject(3).toString();
                    }
                    if (((YailList) marker).size() >= 5) {
                        Log.i(TAG, "Type: " + ((YailList) marker).getObject(4).getClass());
                        Log.i(TAG, "Value: " + ((YailList) marker).getObject(4).toString());
                        snippet = ((YailList) marker).getObject(4).toString();
                    }
                    if (((YailList) marker).size() >= 6) {
                        Log.i(TAG, "Type: " + ((YailList) marker).getObject(5).getClass());
                        Log.i(TAG, "Value: " + ((YailList) marker).getObject(5).toString());
                        if (((YailList) marker).getObject(5) instanceof Boolean) {
                            draggable = ((Boolean) ((YailList) marker).getObject(5)).booleanValue();
                        } else {
                            addOne = false;
                        }
                    }
                    Color.colorToHSV(color, hsv);
                    if (addOne) {
                        int uniqueId = generateMarkerId();
                        markerIds.add(Integer.valueOf(uniqueId));
                        addMarkerToMap(lat, lng, uniqueId, hsv[0], title, snippet, draggable);
                    }
                } else {
                    this.form.dispatchErrorOccurredEvent(this, "AddMarkers", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "marker is not represented as list");
                }
                i = i2 + 1;
            } else {
                return YailList.makeList((List) markerIds);
            }
        }
    }

    private static int generateMarkerId() {
        return snextMarkerId.incrementAndGet();
    }

    private static int generateCircleId() {
        return snextCircleId.incrementAndGet();
    }

    private int addMarkerToMap(Double lat, Double lng, int id, float hue, String title, String snippet, boolean draggable) {
        Log.i(TAG, "@addMarkerToMap");
        LatLng latlng = new LatLng(lat.doubleValue(), lng.doubleValue());
        if (this.mMap == null) {
            setUpMapIfNeeded();
        }
        com.google.android.gms.maps.model.Marker marker = this.mMap.addMarker(new MarkerOptions().position(latlng).icon(BitmapDescriptorFactory.defaultMarker(hue)));
        if (!title.isEmpty()) {
            marker.setTitle(title);
        }
        if (!snippet.isEmpty()) {
            marker.setSnippet(snippet);
        }
        marker.setDraggable(draggable);
        this.markers.put(marker, Integer.valueOf(id));
        return id;
    }

    @SimpleFunction(description = "Add a list of markers composed of name-value pairs. Name fields for a marker are: \"lat\" (type double) [required], \"lng\"(type double) [required], \"color\"(type int)[in hue value ranging from 0~360], \"title\"(type String), \"snippet\"(type String), \"draggable\"(type boolean)")
    public YailList GetMarkers() {
        return this.markersList;
    }

    @SimpleFunction(description = "Adding a list of markers that are represented as JsonArray.  The inner JsonObject represents a markerand is composed of name-value pairs. Name fields for a marker are: \"lat\" (type double) [required], \"lng\"(type double) [required], \"color\"(type int)[in hue value ranging from 0~360], \"title\"(type String), \"snippet\"(type String), \"draggable\"(type boolean)")
    public void AddMarkersFromJson(String jsonString) {
        ArrayList<Integer> markerIds = new ArrayList<>();
        JsonParser parser = new JsonParser();
        float[] hsv = new float[3];
        try {
            JsonElement markerList = parser.parse(jsonString);
            if (markerList.isJsonArray()) {
                JsonArray<JsonElement> markerArray = markerList.getAsJsonArray();
                Log.i(TAG, "It's a JsonArry: " + markerArray.toString());
                for (JsonElement marker : markerArray) {
                    boolean addOne = true;
                    if (marker.isJsonObject()) {
                        JsonObject markerJson = marker.getAsJsonObject();
                        if (markerJson.get("lat") != null && markerJson.get("lng") != null) {
                            JsonPrimitive jpLat = markerJson.get("lat");
                            JsonPrimitive jpLng = markerJson.get("lng");
                            double latitude = 0.0d;
                            double longitude = 0.0d;
                            try {
                                if (jpLat.isString() && jpLng.isString()) {
                                    Log.i(TAG, "jpLat:" + jpLat.toString());
                                    Log.i(TAG, "jpLng:" + jpLng.toString());
                                    latitude = new Double(jpLat.getAsString()).doubleValue();
                                    longitude = new Double(jpLng.getAsString()).doubleValue();
                                    Log.i(TAG, "convert to double:" + latitude + "," + longitude);
                                } else {
                                    latitude = markerJson.get("lat").getAsDouble();
                                    longitude = markerJson.get("lng").getAsDouble();
                                }
                            } catch (NumberFormatException e) {
                                addOne = false;
                            }
                            if (latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                                Log.i(TAG, "Lat/Lng wrong range:" + latitude + "," + longitude);
                                addOne = false;
                            }
                            Color.colorToHSV(this.mMarkerColor, hsv);
                            float defaultColor = hsv[0];
                            float color = markerJson.get(PropertyTypeConstants.PROPERTY_TYPE_COLOR) == null ? defaultColor : markerJson.get(PropertyTypeConstants.PROPERTY_TYPE_COLOR).getAsInt();
                            if (color < 0.0f || color > 360.0f) {
                                Log.i(TAG, "Wrong color");
                                addOne = false;
                            }
                            String title = markerJson.get(Constants.RESPONSE_TITLE) == null ? "" : markerJson.get(Constants.RESPONSE_TITLE).getAsString();
                            String snippet = markerJson.get("snippet") == null ? "" : markerJson.get("snippet").getAsString();
                            boolean draggable = markerJson.get("draggable") == null ? this.mMarkerDraggable : markerJson.get("draggable").getAsBoolean();
                            if (addOne) {
                                Log.i(TAG, "Adding marker" + latitude + "," + longitude);
                                int uniqueId = generateMarkerId();
                                markerIds.add(Integer.valueOf(uniqueId));
                                addMarkerToMap(Double.valueOf(latitude), Double.valueOf(longitude), uniqueId, color, title, snippet, draggable);
                            }
                        }
                    }
                }
            } else {
                this.form.dispatchErrorOccurredEvent(this, "AddMarkersFromJson", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "markers needs to be represented as JsonArray");
                this.markersList = YailList.makeList((List) markerIds);
            }
        } catch (JsonSyntaxException e2) {
            this.form.dispatchErrorOccurredEvent(this, "AddMarkersFromJson", ErrorMessages.ERROR_GOOGLE_MAP_JSON_FORMAT_DECODE_FAILED, jsonString);
            this.markersList = YailList.makeList((List) markerIds);
        }
        this.markersList = YailList.makeList((List) markerIds);
    }

    @SimpleFunction(description = "Adding a list of YailList for markers. The inner YailList represents a marker and is composed of lat(Double) [required], long(Double) [required], color(int)[in hue value ranging from 0-360], title(String), snippet(String), draggable(boolean). Return a list of unique ids for the markers that are added")
    public YailList AddMarkersHue(YailList markers) {
        ArrayList<Integer> markerIds = new ArrayList<>();
        Object[] array = markers.toArray();
        int length = array.length;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= length) {
                return YailList.makeList((List) markerIds);
            }
            Object marker = array[i2];
            boolean addOne = true;
            if (marker instanceof YailList) {
                Log.i(TAG, "Interior YailLiat");
                if (((YailList) marker).size() < 2) {
                    this.form.dispatchErrorOccurredEvent(this, "AddMarkers", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "Need more than 2 inputs");
                    addOne = false;
                }
                Object latObj = ((YailList) marker).getObject(0);
                Object lngObj = ((YailList) marker).getObject(1);
                Log.i(TAG, "Type: " + latObj.getClass());
                Log.i(TAG, "Type: " + lngObj.getClass());
                Double lat = new Double(0.0d);
                Double lng = new Double(0.0d);
                if (!(latObj instanceof DFloNum) || !(lngObj instanceof DFloNum)) {
                    this.form.dispatchErrorOccurredEvent(this, "AddMarkersHue", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "Not a number for latitude or longitude");
                    addOne = false;
                } else {
                    lat = Double.valueOf(((DFloNum) latObj).doubleValue());
                    lng = Double.valueOf(((DFloNum) lngObj).doubleValue());
                }
                if (lat.doubleValue() < -90.0d || lat.doubleValue() > 90.0d || lng.doubleValue() < -180.0d || lng.doubleValue() > 180.0d) {
                    addOne = false;
                    this.form.dispatchErrorOccurredEvent(this, "AddMarkers", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "Range for the latitude or longitude is wrong");
                }
                Integer uniqueId = Integer.valueOf(generateMarkerId());
                float color = 240.0f;
                String title = "";
                String snippet = "";
                boolean draggable = this.mMarkerDraggable;
                if (((YailList) marker).size() >= 3) {
                    Log.i(TAG, "Type: " + ((YailList) marker).getObject(2).getClass());
                    Log.i(TAG, "Value: " + ((YailList) marker).getObject(2).toString());
                    Object colorObj = ((YailList) marker).getObject(2);
                    if (colorObj instanceof IntNum) {
                        color = new Float(((IntNum) ((YailList) marker).getObject(2)).intValue()).floatValue();
                    } else {
                        addOne = false;
                        this.form.dispatchErrorOccurredEvent(this, "AddMarkersHue", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, colorObj.toString() + " is not a number");
                    }
                }
                if (((YailList) marker).size() >= 4) {
                    title = (String) ((YailList) marker).getObject(3);
                    Log.i(TAG, "Type: " + ((YailList) marker).getObject(3).getClass());
                    Log.i(TAG, "Value: " + ((YailList) marker).getObject(3).toString());
                }
                if (((YailList) marker).size() >= 5) {
                    snippet = (String) ((YailList) marker).getObject(4);
                    Log.i(TAG, "Type: " + ((YailList) marker).getObject(4).getClass());
                    Log.i(TAG, "Value: " + ((YailList) marker).getObject(4).toString());
                }
                if (((YailList) marker).size() >= 6) {
                    Log.i(TAG, "Type: " + ((YailList) marker).getObject(5).getClass());
                    Log.i(TAG, "Value: " + ((YailList) marker).getObject(5).toString());
                    if (((YailList) marker).getObject(5) instanceof Boolean) {
                        draggable = ((Boolean) ((YailList) marker).getObject(5)).booleanValue();
                    } else {
                        this.form.dispatchErrorOccurredEvent(this, "AddMarkers", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "marker not as a list");
                        addOne = false;
                    }
                }
                if (addOne) {
                    markerIds.add(uniqueId);
                    addMarkerToMap(lat, lng, uniqueId.intValue(), color, title, snippet, draggable);
                }
                i = i2 + 1;
            } else {
                this.form.dispatchErrorOccurredEvent(this, "AddMarkersHue", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "Marker is not represented as list");
                return YailList.makeList((List) markerIds);
            }
        }
    }

    @SimpleFunction(description = "Set the property of a marker, note that the marker has to be added first or else will throw an exception! Properties include: \"color\"(hue value ranging from 0~360), \"title\", \"snippet\", \"draggable\"(give either true or false as the value).")
    public void UpdateMarker(int markerId, String propertyName, Object value) {
        String property = propertyName.trim();
        String propVal = value.toString().trim();
        Log.i(TAG, "@UpdateMarker");
        Log.i(TAG, "markerId:" + markerId);
        Log.i(TAG, "prop:" + propertyName);
        Log.i(TAG, "value:" + value);
        com.google.android.gms.maps.model.Marker marker = getMarkerIfExisted(markerId);
        Log.i(TAG, "marker?:" + marker);
        if (marker != null) {
            if (property.equals(PropertyTypeConstants.PROPERTY_TYPE_COLOR)) {
                Log.i(TAG, "we are changing color");
                Float hue = new Float(propVal);
                if (hue.floatValue() < 0.0f || hue.floatValue() > 360.0f) {
                    this.form.dispatchErrorOccurredEvent(this, "UpdateMarker", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, hue.toString());
                } else {
                    marker.setIcon(BitmapDescriptorFactory.defaultMarker(new Float(propVal).floatValue()));
                }
            }
            if (property.equals(Constants.RESPONSE_TITLE)) {
                Log.i(TAG, "we are changing title");
                marker.setTitle(propVal);
            }
            if (property.equals("snippet")) {
                Log.i(TAG, "we are changing snippet");
                marker.setSnippet(propVal);
            }
            if (property.equals("draggable")) {
                Log.i(TAG, "we are changing draggable");
                marker.setDraggable(new Boolean(propVal).booleanValue());
            }
        }
    }

    @SimpleFunction(description = "Get all the existing markers's Ids")
    public YailList GetAllMarkerID() {
        return YailList.makeList(this.markers.values());
    }

    private com.google.android.gms.maps.model.Marker getMarkerIfExisted(int markerId) {
        com.google.android.gms.maps.model.Marker marker = (com.google.android.gms.maps.model.Marker) getKeyByValue(this.markers, Integer.valueOf(markerId));
        if (marker.equals(null)) {
            this.form.dispatchErrorOccurredEvent(this, "getMarkerIfExisted", ErrorMessages.ERROR_GOOGLE_MAP_MARKER_NOT_EXIST, Integer.toString(markerId));
        }
        return marker;
    }

    @SimpleFunction(description = "Remove a marker from the map")
    public void RemoveMarker(int markerId) {
        com.google.android.gms.maps.model.Marker marker = getMarkerIfExisted(markerId);
        if (marker != null) {
            this.markers.remove(marker);
            marker.remove();
        }
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
    public void onMarkerDrag(com.google.android.gms.maps.model.Marker marker) {
        Log.i(TAG, "Dragging M:" + marker);
        Integer markerId = this.markers.get(marker);
        if (markerId != null) {
            LatLng latlng = marker.getPosition();
            OnMarkerDrag(markerId.intValue(), latlng.latitude, latlng.longitude);
        }
        for (DraggableCircle dCircle : this.mCircles) {
            if (dCircle.getCenterMarker().equals(marker) || dCircle.getRadiusMarker().equals(marker)) {
                dCircle.onMarkerMoved(marker);
            }
        }
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
    public void onMarkerDragEnd(com.google.android.gms.maps.model.Marker marker) {
        Integer markerId = this.markers.get(marker);
        if (markerId != null) {
            LatLng latlng = marker.getPosition();
            OnMarkerDragEnd(markerId.intValue(), latlng.latitude, latlng.longitude);
        }
        for (DraggableCircle dCircle : this.mCircles) {
            if (dCircle.getCenterMarker().equals(marker) || dCircle.getRadiusMarker().equals(marker)) {
                dCircle.onMarkerMoved(marker);
                int uid = this.circles.get(dCircle).intValue();
                LatLng center = dCircle.getCenterMarker().getPosition();
                FinishedDraggingCircle(uid, center.latitude, center.longitude, dCircle.getRadius().doubleValue());
            }
        }
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
    public void onMarkerDragStart(com.google.android.gms.maps.model.Marker marker) {
        Integer markerId = this.markers.get(marker);
        if (markerId != null) {
            LatLng latLng = marker.getPosition();
            OnMarkerDragStart(markerId.intValue(), latLng.latitude, latLng.longitude);
        }
        for (DraggableCircle dCircle : this.mCircles) {
            if (dCircle.getCenterMarker().equals(marker) || dCircle.getRadiusMarker().equals(marker)) {
                dCircle.onMarkerMoved(marker);
            }
        }
    }

    @SimpleEvent(description = "When a marker starts been dragged")
    public void OnMarkerDragStart(final int markerId, final double latitude, final double longitude) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.3
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "a marker:" + markerId + "starts been dragged");
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnMarkerDragStart", Integer.valueOf(markerId), Double.valueOf(latitude), Double.valueOf(longitude));
            }
        });
    }

    @SimpleEvent(description = "When a marker is been dragged")
    public void OnMarkerDrag(final int markerId, final double latitude, final double longitude) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.4
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "a marker:" + markerId + "is been dragged");
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnMarkerDrag", Integer.valueOf(markerId), Double.valueOf(latitude), Double.valueOf(longitude));
            }
        });
    }

    @SimpleEvent(description = "When the user drags a marker and finish the action, returning marker's id and it's latest position")
    public void OnMarkerDragEnd(final int markerId, final double latitude, final double longitude) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.5
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "a marker:" + markerId + "finishes been dragged");
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnMarkerDragEnd", Integer.valueOf(markerId), Double.valueOf(latitude), Double.valueOf(longitude));
            }
        });
    }

    @SimpleEvent(description = "When a marker is clicked")
    public void OnMarkerClick(final int markerId, final double latitude, final double longitude) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.6
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "a marker:" + markerId + "is clicked");
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnMarkerClick", Integer.valueOf(markerId), Double.valueOf(latitude), Double.valueOf(longitude));
            }
        });
    }

    @SimpleEvent(description = "When the marker's infowindow is clicked, returning marker's id")
    public void InfoWindowClicked(final int markerId) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.7
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "A marker: " + markerId + " its info window is clicked");
                EventDispatcher.dispatchEvent(GoogleMap.this, "InfoWindowClicked", Integer.valueOf(markerId));
            }
        });
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnInfoWindowClickListener
    public void onInfoWindowClick(com.google.android.gms.maps.model.Marker marker) {
        Integer markerId = this.markers.get(marker);
        InfoWindowClicked(markerId.intValue());
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
    public boolean onMarkerClick(com.google.android.gms.maps.model.Marker marker) {
        Integer markerId = this.markers.get(marker);
        LatLng latLng = marker.getPosition();
        OnMarkerClick(markerId.intValue(), latLng.latitude, latLng.longitude);
        return false;
    }

    private <T, E> T getKeyByValue(java.util.Map<T, E> map, E value) {
        for (Map.Entry<T, E> entry : map.entrySet()) {
            if (value.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnCameraChangeListener
    public void onCameraChange(CameraPosition position) {
        Double lat = Double.valueOf(position.target.latitude);
        Double lng = Double.valueOf(position.target.longitude);
        Float bearing = Float.valueOf(position.bearing);
        Float tilt = Float.valueOf(position.tilt);
        Float zoom = Float.valueOf(position.zoom);
        CameraPositionChanged(lat.doubleValue(), lng.doubleValue(), bearing.floatValue(), tilt.floatValue(), zoom.floatValue());
    }

    @SimpleEvent(description = "Called after the camera position of a map has changed.")
    public void CameraPositionChanged(final double lat, final double lng, final float bearing, final float tilt, final float zoom) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.8
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "Camera's position has changed:" + lat + ", " + lng + ", " + bearing + "," + tilt + ", " + zoom);
                EventDispatcher.dispatchEvent(GoogleMap.this, "CameraPositionChanged", Double.valueOf(lat), Double.valueOf(lng), Float.valueOf(bearing), Float.valueOf(tilt), Float.valueOf(zoom));
            }
        });
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMapLongClickListener
    public void onMapLongClick(LatLng latLng) {
        OnMapLongClick(latLng.latitude, latLng.longitude);
    }

    @SimpleEvent(description = "Called when the user makes a long-press gesture on the map")
    public void OnMapLongClick(final double lat, final double lng) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.9
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "Map is longclicked at:" + lat + ", " + lng);
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnMapLongClick", Double.valueOf(lat), Double.valueOf(lng));
            }
        });
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
    public void onMapClick(LatLng latLng) {
        Log.i(TAG, "receive google maps's onMapClick");
        OnMapClick(latLng.latitude, latLng.longitude);
    }

    @SimpleEvent(description = "Called when the user makes a tap gesture on the map")
    public void OnMapClick(final double lat, final double lng) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.10
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "map is clicked at:" + lat + ", " + lng);
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnMapClick", Double.valueOf(lat), Double.valueOf(lng));
            }
        });
    }

    @SimpleFunction(description = "Move the map's camera to the specified position and zoom level")
    public void MoveCamera(double lat, double lng, float zoom) {
        if (this.mMap != null) {
            this.mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(lat, lng), zoom));
        }
    }

    @SimpleFunction(description = "Transforms the camera such that the specified latitude/longitude bounds are centered on screen at the greatest possible zoom level. Need to specify both latitudes and longitudes for both northeast location and southwest location of the bounding box")
    public void BoundCamera(double neLat, double neLng, double swLat, double swLng) {
        LatLng northeast = new LatLng(neLat, neLng);
        LatLng southwest = new LatLng(swLat, swLng);
        LatLngBounds bounds = new LatLngBounds(northeast, southwest);
        CameraUpdate cameraUpdate = CameraUpdateFactory.newLatLngBounds(bounds, 0);
        this.mMap.moveCamera(cameraUpdate);
    }

    private class DraggableCircle {
        private final com.google.android.gms.maps.model.Marker centerMarker;
        private final com.google.android.gms.maps.model.Circle circle;
        private double radius;
        private com.google.android.gms.maps.model.Marker radiusMarker;

        public DraggableCircle(LatLng center, double radius, float strokeWidth, int strokeColor, int fillColor) {
            this.radius = radius;
            this.centerMarker = GoogleMap.this.mMap.addMarker(new MarkerOptions().position(center).draggable(true));
            this.radiusMarker = GoogleMap.this.mMap.addMarker(new MarkerOptions().position(GoogleMap.toRadiusLatLng(center, radius)).draggable(true).icon(BitmapDescriptorFactory.defaultMarker(210.0f)));
            this.circle = GoogleMap.this.mMap.addCircle(new CircleOptions().center(center).radius(radius).strokeWidth(strokeWidth).strokeColor(strokeColor).fillColor(fillColor));
        }

        public DraggableCircle(LatLng center, LatLng radiusLatLng, float strokeWidth, int strokeColor, int fillColor) {
            this.radius = GoogleMap.toRadiusMeters(center, radiusLatLng);
            this.centerMarker = GoogleMap.this.mMap.addMarker(new MarkerOptions().position(center).draggable(true));
            this.radiusMarker = GoogleMap.this.mMap.addMarker(new MarkerOptions().position(radiusLatLng).draggable(true).icon(BitmapDescriptorFactory.defaultMarker(210.0f)));
            this.circle = GoogleMap.this.mMap.addCircle(new CircleOptions().center(center).radius(this.radius).strokeWidth(strokeWidth).strokeColor(strokeColor).fillColor(fillColor));
        }

        public DraggableCircle(com.google.android.gms.maps.model.Marker center, com.google.android.gms.maps.model.Marker radius, float strokeWidth, int strokeColor, int fillColor) {
            this.radius = GoogleMap.toRadiusMeters(center.getPosition(), radius.getPosition());
            this.centerMarker = center;
            this.radiusMarker = radius;
            this.circle = GoogleMap.this.mMap.addCircle(new CircleOptions().center(center.getPosition()).radius(this.radius).strokeWidth(strokeWidth).strokeColor(strokeColor).fillColor(fillColor));
        }

        public boolean onMarkerMoved(com.google.android.gms.maps.model.Marker marker) {
            if (marker.equals(this.centerMarker)) {
                this.circle.setCenter(marker.getPosition());
                this.radiusMarker.setPosition(GoogleMap.toRadiusLatLng(marker.getPosition(), this.radius));
                return true;
            }
            if (marker.equals(this.radiusMarker)) {
                this.radius = GoogleMap.toRadiusMeters(this.centerMarker.getPosition(), this.radiusMarker.getPosition());
                this.circle.setRadius(this.radius);
                return true;
            }
            return false;
        }

        public void removeFromMap() {
            this.circle.remove();
            this.centerMarker.remove();
            this.radiusMarker.remove();
        }

        public com.google.android.gms.maps.model.Marker getCenterMarker() {
            return this.centerMarker;
        }

        public com.google.android.gms.maps.model.Marker getRadiusMarker() {
            return this.radiusMarker;
        }

        public com.google.android.gms.maps.model.Circle getCircle() {
            return this.circle;
        }

        public Double getRadius() {
            return Double.valueOf(this.radius);
        }

        public void setRadiusMarker(com.google.android.gms.maps.model.Marker marker) {
            this.radiusMarker = marker;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LatLng toRadiusLatLng(LatLng center, double radius) {
        double radiusAngle = Math.toDegrees(radius / 6371009.0d) / Math.cos(Math.toRadians(center.latitude));
        return new LatLng(center.latitude, center.longitude + radiusAngle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double toRadiusMeters(LatLng center, LatLng radius) {
        float[] result = new float[1];
        Location.distanceBetween(center.latitude, center.longitude, radius.latitude, radius.longitude, result);
        return result[0];
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult arg0) {
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(Bundle arg0) {
        Log.i(TAG, "onConnected to location listener.....");
        LocationServices.FusedLocationApi.requestLocationUpdates(this.mGoogleApiClient, REQUEST, this);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        if (this.mGoogleApiClient != null) {
            this.mGoogleApiClient.disconnect();
        }
    }

    @Override // com.google.android.gms.location.LocationListener
    public void onLocationChanged(Location location) {
        OnLocationChanged(location.getLatitude(), location.getLongitude());
    }

    @SimpleEvent(description = "Triggers this event when user location has changed. Only works when EnableMylocation is set to true")
    public void OnLocationChanged(final double lat, final double lng) {
        this.context.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.GoogleMap.11
            @Override // java.lang.Runnable
            public void run() {
                Log.i(GoogleMap.TAG, "location changed" + lat + lng);
                EventDispatcher.dispatchEvent(GoogleMap.this, "OnLocationChanged", Double.valueOf(lat), Double.valueOf(lng));
            }
        });
    }

    @SimpleFunction
    public void addPolygon(double latMin, double latMax, double lonMin, double lonMax) {
        PolygonOptions rectOptions = new PolygonOptions().add(new LatLng(latMin, lonMax), new LatLng(latMax, lonMax), new LatLng(latMax, lonMin), new LatLng(latMin, lonMin), new LatLng(latMin, lonMax));
        com.google.android.gms.maps.model.Polygon polygon = this.mMap.addPolygon(rectOptions);
        this.polygons.put(polygon, 1);
    }

    @SimpleFunction
    public void clearAllPolygons() {
        Set<com.google.android.gms.maps.model.Polygon> setOfPolygon = this.polygons.keySet();
        for (com.google.android.gms.maps.model.Polygon p : setOfPolygon) {
            p.remove();
        }
    }

    @SimpleFunction
    public void drawCentralSquare() {
        LatLngBounds latLngBounds = this.mMap.getProjection().getVisibleRegion().latLngBounds;
        LatLng ne = latLngBounds.northeast;
        LatLng sw = latLngBounds.southwest;
        double d = ne.latitude;
        double d2 = ne.latitude;
        double lat4 = sw.latitude;
        double lng4 = sw.longitude;
        double latC = this.mMap.getCameraPosition().target.latitude;
        double lngC = this.mMap.getCameraPosition().target.longitude;
        double latDiff2 = (latC - lat4) * 0.5d;
        double lngDiff2 = (lngC - lng4) * 0.5d;
        AddMarkersFromJson("[{lat:" + latC + ",lng:" + lngC + "}]");
        PolygonOptions rectOptions = new PolygonOptions().add(new LatLng(latC + latDiff2, lngC + lngDiff2), new LatLng(latC - latDiff2, lngC + lngDiff2), new LatLng(latC - latDiff2, lngC - lngDiff2), new LatLng(latC + latDiff2, lngC - lngDiff2), new LatLng(latC + latDiff2, lngC + lngDiff2));
        com.google.android.gms.maps.model.Polygon polygon = this.mMap.addPolygon(rectOptions);
        this.polygons.put(polygon, 1);
    }

    @SimpleFunction
    public String getBoundingBox(double latitudeInDegrees, double longitudeInDegrees, double halfSideInKm) {
        double lat = Math.toRadians(latitudeInDegrees);
        double lon = Math.toRadians(longitudeInDegrees);
        double halfSide = 1000.0d * halfSideInKm;
        double An = 6378137.0d * 6378137.0d * Math.cos(lat);
        double Bn = 6356752.3d * 6356752.3d * Math.sin(lat);
        double Ad = 6378137.0d * Math.cos(lat);
        double Bd = 6356752.3d * Math.sin(lat);
        double radius = Math.sqrt(((An * An) + (Bn * Bn)) / ((Ad * Ad) + (Bd * Bd)));
        double pradius = radius * Math.cos(lat);
        double latMin = lat - (halfSide / radius);
        double latMax = lat + (halfSide / radius);
        double lonMin = lon - (halfSide / pradius);
        double lonMax = lon + (halfSide / pradius);
        String coordinates = Math.toDegrees(latMin) + "," + Math.toDegrees(lonMin) + "," + Math.toDegrees(latMax) + "," + Math.toDegrees(lonMax);
        return coordinates;
    }

    @SimpleFunction
    public void addOverlay() {
        LatLng NEWARK = new LatLng(40.714086d, -74.228697d);
        GroundOverlayOptions newarkMap = new GroundOverlayOptions().position(NEWARK, 8600.0f, 6500.0f);
        this.mMap.addGroundOverlay(newarkMap);
    }

    @SimpleFunction
    public void addTileOverlay() {
        int i = 256;
        TileProvider tileProvider = new UrlTileProvider(i, i) { // from class: com.google.appinventor.components.runtime.GoogleMap.12
            @Override // com.google.android.gms.maps.model.UrlTileProvider
            public URL getTileUrl(int x, int y, int zoom) {
                String s = String.format("http://my.image.server/images/%d/%d/%d.png", Integer.valueOf(zoom), Integer.valueOf(x), Integer.valueOf(y));
                if (!checkTileExists(x, y, zoom)) {
                    return null;
                }
                try {
                    return new URL(s);
                } catch (MalformedURLException e) {
                    throw new AssertionError(e);
                }
            }

            private boolean checkTileExists(int x, int y, int zoom) {
                return zoom >= 12 && zoom <= 16;
            }
        };
        this.mMap.addTileOverlay(new TileOverlayOptions().tileProvider(tileProvider));
    }

    @SimpleFunction
    public String getMapCenter() {
        LatLng latLng = this.mMap.getCameraPosition().target;
        return latLng.toString();
    }

    @SimpleFunction
    public float getZoomLevelInfo() {
        return this.mMap.getCameraPosition().zoom;
    }
}
