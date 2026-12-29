# swagger_client.ModelControllerApi

All URIs are relative to *http://localhost:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_model**](ModelControllerApi.md#create_model) | **POST** /api/models | 
[**delete_model**](ModelControllerApi.md#delete_model) | **DELETE** /api/models/{id} | 
[**get_all_models**](ModelControllerApi.md#get_all_models) | **GET** /api/models | 
[**get_model_by_id**](ModelControllerApi.md#get_model_by_id) | **GET** /api/models/{id} | 
[**get_models_by_owner**](ModelControllerApi.md#get_models_by_owner) | **GET** /api/users/{ownerId}/models | 
[**get_models_by_tag**](ModelControllerApi.md#get_models_by_tag) | **GET** /api/tags/{tag}/models | 
[**search_models1**](ModelControllerApi.md#search_models1) | **GET** /api/models/search | 
[**update_model**](ModelControllerApi.md#update_model) | **PATCH** /api/models/{id} | 

# **create_model**
> ModelFullDto create_model(body)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
body = swagger_client.ModelCreateDto() # ModelCreateDto | 

try:
    api_response = api_instance.create_model(body)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->create_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**ModelCreateDto**](ModelCreateDto.md)|  | 

### Return type

[**ModelFullDto**](ModelFullDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_model**
> object delete_model(id)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
id = NULL # object | 

try:
    api_response = api_instance.delete_model(id)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->delete_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**object**](.md)|  | 

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_all_models**
> object get_all_models(page=page, limit=limit, x_api_version=x_api_version)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)
x_api_version = null # object |  (optional) (default to null)

try:
    api_response = api_instance.get_all_models(page=page, limit=limit, x_api_version=x_api_version)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->get_all_models: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]
 **x_api_version** | [**object**](.md)|  | [optional] [default to null]

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_model_by_id**
> EntityModelModelFullDto get_model_by_id(id)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
id = NULL # object | 

try:
    api_response = api_instance.get_model_by_id(id)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->get_model_by_id: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**object**](.md)|  | 

### Return type

[**EntityModelModelFullDto**](EntityModelModelFullDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_models_by_owner**
> CollectionModelEntityModelModelPreviewDto get_models_by_owner(owner_id, page=page, limit=limit)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
owner_id = NULL # object | 
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)

try:
    api_response = api_instance.get_models_by_owner(owner_id, page=page, limit=limit)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->get_models_by_owner: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **owner_id** | [**object**](.md)|  | 
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]

### Return type

[**CollectionModelEntityModelModelPreviewDto**](CollectionModelEntityModelModelPreviewDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_models_by_tag**
> CollectionModelEntityModelModelPreviewDto get_models_by_tag(tag, page=page, limit=limit)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
tag = NULL # object | 
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)

try:
    api_response = api_instance.get_models_by_tag(tag, page=page, limit=limit)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->get_models_by_tag: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **tag** | [**object**](.md)|  | 
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]

### Return type

[**CollectionModelEntityModelModelPreviewDto**](CollectionModelEntityModelModelPreviewDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **search_models1**
> object search_models1(page=page, limit=limit, sort_by=sort_by, direction=direction, framework=framework, search=search, x_api_version=x_api_version)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)
sort_by = publishDate # object |  (optional) (default to publishDate)
direction = DESC # object |  (optional) (default to DESC)
framework = NULL # object |  (optional)
search = NULL # object |  (optional)
x_api_version = NULL # object |  (optional)

try:
    api_response = api_instance.search_models1(page=page, limit=limit, sort_by=sort_by, direction=direction, framework=framework, search=search, x_api_version=x_api_version)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->search_models1: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]
 **sort_by** | [**object**](.md)|  | [optional] [default to publishDate]
 **direction** | [**object**](.md)|  | [optional] [default to DESC]
 **framework** | [**object**](.md)|  | [optional] 
 **search** | [**object**](.md)|  | [optional] 
 **x_api_version** | [**object**](.md)|  | [optional] 

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_model**
> ModelFullDto update_model(body, id)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelControllerApi()
body = swagger_client.ModelUpdateDto() # ModelUpdateDto | 
id = NULL # object | 

try:
    api_response = api_instance.update_model(body, id)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelControllerApi->update_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**ModelUpdateDto**](ModelUpdateDto.md)|  | 
 **id** | [**object**](.md)|  | 

### Return type

[**ModelFullDto**](ModelFullDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

