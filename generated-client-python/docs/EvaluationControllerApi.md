# swagger_client.EvaluationControllerApi

All URIs are relative to *http://localhost:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_evaluation**](EvaluationControllerApi.md#create_evaluation) | **POST** /evaluations | 
[**delete_evaluation**](EvaluationControllerApi.md#delete_evaluation) | **DELETE** /evaluations/{id} | 
[**get_all_evaluations**](EvaluationControllerApi.md#get_all_evaluations) | **GET** /evaluations | 
[**get_evaluations_by_author**](EvaluationControllerApi.md#get_evaluations_by_author) | **GET** /users/{authorId}/evaluations | 
[**get_evaluations_by_model**](EvaluationControllerApi.md#get_evaluations_by_model) | **GET** /models/{modelId}/evaluations | 

# **create_evaluation**
> EvaluationDto create_evaluation(body)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.EvaluationControllerApi()
body = swagger_client.EvaluationCreateDto() # EvaluationCreateDto | 

try:
    api_response = api_instance.create_evaluation(body)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationControllerApi->create_evaluation: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**EvaluationCreateDto**](EvaluationCreateDto.md)|  | 

### Return type

[**EvaluationDto**](EvaluationDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_evaluation**
> object delete_evaluation(id)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.EvaluationControllerApi()
id = NULL # object | 

try:
    api_response = api_instance.delete_evaluation(id)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationControllerApi->delete_evaluation: %s\n" % e)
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

# **get_all_evaluations**
> object get_all_evaluations(page=page, limit=limit)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.EvaluationControllerApi()
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)

try:
    api_response = api_instance.get_all_evaluations(page=page, limit=limit)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationControllerApi->get_all_evaluations: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_evaluations_by_author**
> object get_evaluations_by_author(author_id, page=page, limit=limit)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.EvaluationControllerApi()
author_id = NULL # object | 
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)

try:
    api_response = api_instance.get_evaluations_by_author(author_id, page=page, limit=limit)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationControllerApi->get_evaluations_by_author: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **author_id** | [**object**](.md)|  | 
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_evaluations_by_model**
> object get_evaluations_by_model(model_id, page=page, limit=limit)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.EvaluationControllerApi()
model_id = NULL # object | 
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)

try:
    api_response = api_instance.get_evaluations_by_model(model_id, page=page, limit=limit)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationControllerApi->get_evaluations_by_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **model_id** | [**object**](.md)|  | 
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

