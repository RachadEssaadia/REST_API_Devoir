import swagger_client
from swagger_client.rest import ApiException

configuration = swagger_client.Configuration()
configuration.host = "http://localhost:8081"

api_client = swagger_client.ApiClient(configuration)

api = swagger_client.ModelV1ControllerApi(api_client)

try:
    result = api.get_all_models1(page=0, limit=10)
    print("Connexion réussie !")
    print(result)

except ApiException as e:
    print("Erreur API :", e)